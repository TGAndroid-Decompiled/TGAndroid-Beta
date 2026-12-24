package defpackage;

import android.content.Context;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_account;
public abstract class n4b {
    public static String a(TelephonyManager telephonyManager, int i) {
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                String simOperatorName = telephonyManager.createForSubscriptionId(i).getSimOperatorName();
                if (TextUtils.isEmpty(simOperatorName)) {
                    return null;
                }
                return simOperatorName;
            }
            String simOperatorName2 = telephonyManager.getSimOperatorName();
            if (TextUtils.isEmpty(simOperatorName2)) {
                return null;
            }
            return simOperatorName2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static TL_account.inputSimBindDiagnosticSubscription b(TelephonyManager telephonyManager, int i, int i2, int i3) {
        TL_account.inputSimBindDiagnosticSubscription inputsimbinddiagnosticsubscription = new TL_account.inputSimBindDiagnosticSubscription();
        inputsimbinddiagnosticsubscription.subscription_id = i;
        if (i2 >= 0 && i2 <= 7) {
            inputsimbinddiagnosticsubscription.slot_index = i2;
            inputsimbinddiagnosticsubscription.flags |= 1;
        }
        if (i3 >= 0) {
            inputsimbinddiagnosticsubscription.sim_state = i3;
            inputsimbinddiagnosticsubscription.flags |= 2;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                String simOperator = telephonyManager.createForSubscriptionId(i).getSimOperator();
                if (simOperator != null && simOperator.matches("[0-9]{5,6}")) {
                    inputsimbinddiagnosticsubscription.home_mcc_mnc = simOperator;
                }
            } catch (Throwable unused) {
            }
        }
        return inputsimbinddiagnosticsubscription;
    }

    public static void c(Context context, TelephonyManager telephonyManager, ArrayList arrayList, ArrayList arrayList2) {
        List<SubscriptionInfo> list;
        String a;
        if (context.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
            try {
                SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                if (subscriptionManager != null) {
                    list = subscriptionManager.getActiveSubscriptionInfoList();
                } else {
                    list = null;
                }
                if (list != null) {
                    for (SubscriptionInfo subscriptionInfo : list) {
                        int subscriptionId = subscriptionInfo.getSubscriptionId();
                        if (!arrayList.contains(Integer.valueOf(subscriptionId))) {
                            arrayList.add(Integer.valueOf(subscriptionId));
                            CharSequence carrierName = subscriptionInfo.getCarrierName();
                            if (carrierName != null) {
                                a = carrierName.toString();
                                if (TextUtils.isEmpty(a)) {
                                    a = null;
                                }
                            } else {
                                a = a(telephonyManager, subscriptionId);
                            }
                            arrayList2.add(a);
                        }
                    }
                }
            } catch (Throwable th) {
                tk4.g(th, true);
            }
        }
    }

    public static boolean d(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature("android.hardware.telephony");
        } catch (Exception unused) {
            return false;
        }
    }

    public static defpackage.oe8 e(android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n4b.e(android.content.Context):oe8");
    }

    public static ArrayList f(Context context, int[] iArr) {
        int phoneCount;
        boolean z;
        List<SubscriptionInfo> list;
        int i;
        int simState;
        iArr[0] = 0;
        ArrayList arrayList = new ArrayList();
        if (d(context)) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    if (Build.VERSION.SDK_INT >= 30) {
                        phoneCount = telephonyManager.getActiveModemCount();
                    } else {
                        phoneCount = telephonyManager.getPhoneCount();
                    }
                    int i2 = 0;
                    boolean z2 = false;
                    while (true) {
                        int i3 = -1;
                        if (i2 >= Math.max(1, phoneCount)) {
                            break;
                        }
                        int i4 = Build.VERSION.SDK_INT;
                        if (i4 >= 26) {
                            simState = telephonyManager.getSimState(i2);
                        } else {
                            if (i2 == 0) {
                                simState = telephonyManager.getSimState();
                            }
                            z2 = true;
                            i2++;
                        }
                        if (simState == 5) {
                            iArr[0] = iArr[0] + 1;
                            if (i4 >= 29) {
                                i3 = g(context, i2);
                            }
                            if (i3 >= 0) {
                                arrayList.add(b(telephonyManager, i3, i2, simState));
                            }
                            z2 = true;
                        }
                        i2++;
                    }
                    if (z2) {
                        if (context.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
                            if (subscriptionManager != null) {
                                list = subscriptionManager.getActiveSubscriptionInfoList();
                            } else {
                                list = null;
                            }
                            if (list != null) {
                                arrayList.clear();
                                for (SubscriptionInfo subscriptionInfo : list) {
                                    int simSlotIndex = subscriptionInfo.getSimSlotIndex();
                                    if (Build.VERSION.SDK_INT >= 26 && simSlotIndex >= 0) {
                                        i = telephonyManager.getSimState(simSlotIndex);
                                    } else {
                                        i = -1;
                                    }
                                    arrayList.add(b(telephonyManager, subscriptionInfo.getSubscriptionId(), simSlotIndex, i));
                                }
                                iArr[0] = Math.max(iArr[0], arrayList.size());
                                z2 = false;
                            }
                        }
                    }
                    while (arrayList.size() > 8) {
                        arrayList.remove(arrayList.size() - 1);
                    }
                    iArr[0] = Math.min(iArr[0], 8);
                    if (z2) {
                    }
                }
                return null;
            } catch (Throwable th) {
                tk4.g(th, true);
                return null;
            }
        }
        return arrayList;
    }

    public static int g(Context context, int i) {
        int[] subscriptionIds;
        if (Build.VERSION.SDK_INT >= 34) {
            int subscriptionId = SubscriptionManager.getSubscriptionId(i);
            if (!SubscriptionManager.isValidSubscriptionId(subscriptionId)) {
                return -1;
            }
            return subscriptionId;
        }
        SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
        if (subscriptionManager != null && (subscriptionIds = subscriptionManager.getSubscriptionIds(i)) != null && subscriptionIds.length > 0) {
            return subscriptionIds[0];
        }
        return -1;
    }
}
