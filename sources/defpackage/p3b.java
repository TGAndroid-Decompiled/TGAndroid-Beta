package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_account;
public abstract class p3b {
    public static void a(TL_account.inputSimStatus inputsimstatus, ArrayList arrayList, boolean z, int i) {
        boolean z2;
        int size = arrayList.size();
        TL_account.inputSimSlot inputsimslot = null;
        boolean z3 = false;
        TL_account.inputSimSlot inputsimslot2 = null;
        TL_account.inputSimSlot inputsimslot3 = null;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            TL_account.inputSimSlot inputsimslot4 = (TL_account.inputSimSlot) obj;
            if ((inputsimslot4.flags & 1) != 0) {
                i2++;
                if (inputsimslot4.subscription_id == i) {
                    inputsimslot3 = inputsimslot4;
                }
            }
            if (inputsimslot4.number_readable) {
                i3++;
            }
            if (inputsimslot4.number_matches && (inputsimslot2 == null || inputsimslot4 == inputsimslot3)) {
                inputsimslot2 = inputsimslot4;
            }
        }
        if (!z) {
            inputsimstatus.status = new TL_account.simMatchStatusNoPermission();
            if (i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (inputsimslot3 != null) {
                inputsimstatus.matched_subscription_id = inputsimslot3.subscription_id;
                inputsimstatus.flags |= 2;
            } else if (!z2) {
                if (arrayList.size() == 1 && i2 == 1) {
                    inputsimstatus.matched_subscription_id = ((TL_account.inputSimSlot) arrayList.get(0)).subscription_id;
                    inputsimstatus.flags |= 2;
                } else if (arrayList.size() > 1) {
                    inputsimstatus.ambiguous = true;
                }
            }
        } else if (inputsimslot2 != null) {
            inputsimstatus.status = new TL_account.simMatchStatusMatched();
            inputsimstatus.matched_subscription_id = inputsimslot2.subscription_id;
            inputsimstatus.flags |= 2;
        } else if (i3 == arrayList.size()) {
            inputsimstatus.status = new TL_account.simMatchStatusNumberMismatch();
            if (inputsimslot3 != null) {
                inputsimstatus.matched_subscription_id = inputsimslot3.subscription_id;
                inputsimstatus.flags |= 2;
            }
        } else {
            inputsimstatus.status = new TL_account.simMatchStatusNoNumberOnSim();
            if (inputsimslot3 != null && !inputsimslot3.number_readable) {
                inputsimstatus.matched_subscription_id = inputsimslot3.subscription_id;
                inputsimstatus.flags |= 2;
            } else if (i <= 0) {
                int size2 = arrayList.size();
                int i5 = 0;
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    TL_account.inputSimSlot inputsimslot5 = (TL_account.inputSimSlot) obj2;
                    if (!inputsimslot5.number_readable) {
                        i5++;
                        inputsimslot = inputsimslot5;
                    }
                }
                if (i5 == 1 && (inputsimslot.flags & 1) != 0) {
                    inputsimstatus.matched_subscription_id = inputsimslot.subscription_id;
                    inputsimstatus.flags |= 2;
                    return;
                }
                if (i5 > 1) {
                    z3 = true;
                }
                inputsimstatus.ambiguous = z3;
            }
        }
    }

    public static boolean b(Context context) {
        if (context.checkSelfPermission(c()) == 0) {
            return true;
        }
        return false;
    }

    public static String c() {
        if (Build.VERSION.SDK_INT >= 29) {
            return "android.permission.READ_PHONE_NUMBERS";
        }
        return "android.permission.READ_PHONE_STATE";
    }

    public static defpackage.o3b d(int r22, android.content.Context r23, java.lang.String r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p3b.d(int, android.content.Context, java.lang.String):o3b");
    }

    public static TL_account.inputSimEnvironment e(Context context) {
        Network network;
        NetworkCapabilities networkCapabilities;
        boolean z;
        TL_account.inputSimEnvironment inputsimenvironment = new TL_account.inputSimEnvironment();
        String str = null;
        boolean z2 = true;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                network = connectivityManager.getActiveNetwork();
            } else {
                network = null;
            }
            if (network != null) {
                networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            } else {
                networkCapabilities = null;
            }
            if (networkCapabilities != null) {
                if (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(3)) {
                    z = false;
                } else {
                    z = true;
                }
                inputsimenvironment.wifi = z;
                inputsimenvironment.cellular = networkCapabilities.hasTransport(0);
                inputsimenvironment.vpn = networkCapabilities.hasTransport(4);
            }
        } catch (Throwable unused) {
        }
        try {
            if (Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) == 0) {
                z2 = false;
            }
            inputsimenvironment.airplane = z2;
        } catch (Throwable unused2) {
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null && !inputsimenvironment.airplane) {
                inputsimenvironment.roaming = telephonyManager.isNetworkRoaming();
                String networkOperator = telephonyManager.getNetworkOperator();
                if (networkOperator != null && networkOperator.matches("[0-9]{5,6}")) {
                    str = networkOperator;
                }
                inputsimenvironment.network_mcc_mnc = str;
            }
        } catch (Throwable unused3) {
        }
        return inputsimenvironment;
    }

    public static String f(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt >= '0' && charAt <= '9') {
                sb.append(charAt);
            }
        }
        while (i < sb.length() && sb.charAt(i) == '0') {
            i++;
        }
        return sb.substring(i);
    }
}
