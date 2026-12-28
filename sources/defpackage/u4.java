package defpackage;

import android.content.Context;
import android.content.Intent;
import android.credentials.CreateCredentialException;
import android.credentials.CreateCredentialResponse;
import android.credentials.Credential;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
public abstract class u4 {
    public static boolean a(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        if (f != f2 || f2 != fArr[2]) {
            return false;
        }
        return true;
    }

    public static String b(TelephonyManager telephonyManager, int i) {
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

    public static o7c c(TelephonyManager telephonyManager, int i, int i2, int i3) {
        ?? tLObject = new TLObject();
        tLObject.subscription_id = i;
        if (i2 >= 0 && i2 <= 7) {
            tLObject.slot_index = i2;
            tLObject.flags |= 1;
        }
        if (i3 >= 0) {
            tLObject.sim_state = i3;
            tLObject.flags |= 2;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                String simOperator = telephonyManager.createForSubscriptionId(i).getSimOperator();
                if (simOperator != null && simOperator.matches("[0-9]{5,6}")) {
                    tLObject.home_mcc_mnc = simOperator;
                }
            } catch (Throwable unused) {
            }
        }
        return tLObject;
    }

    public static s23 d(Intent intent) {
        CreateCredentialException serializableExtra = intent.getSerializableExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION", CreateCredentialException.class);
        if (serializableExtra == null) {
            return null;
        }
        String type = serializableExtra.getType();
        type.getClass();
        return mdh.a(serializableExtra.getMessage(), type);
    }

    public static z23 e(String str, Intent intent) {
        CreateCredentialResponse createCredentialResponse = (CreateCredentialResponse) intent.getParcelableExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE", CreateCredentialResponse.class);
        if (createCredentialResponse == null) {
            return null;
        }
        Bundle data = createCredentialResponse.getData();
        data.getClass();
        return kfh.a(str, data);
    }

    public static q05 f(Intent intent) {
        intent.getClass();
        GetCredentialException serializableExtra = intent.getSerializableExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION", GetCredentialException.class);
        if (serializableExtra == null) {
            return null;
        }
        String type = serializableExtra.getType();
        type.getClass();
        return mdh.b(serializableExtra.getMessage(), type);
    }

    public static t05 g(Intent intent) {
        intent.getClass();
        GetCredentialResponse getCredentialResponse = (GetCredentialResponse) intent.getParcelableExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE", GetCredentialResponse.class);
        if (getCredentialResponse == null) {
            return null;
        }
        Credential credential = getCredentialResponse.getCredential();
        credential.getClass();
        String type = credential.getType();
        type.getClass();
        Bundle data = credential.getData();
        data.getClass();
        return new t05(ofh.a(type, data));
    }

    public static void h(Context context, TelephonyManager telephonyManager, ArrayList arrayList, ArrayList arrayList2) {
        List<SubscriptionInfo> list;
        String b;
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
                                b = carrierName.toString();
                                if (TextUtils.isEmpty(b)) {
                                    b = null;
                                }
                            } else {
                                b = b(telephonyManager, subscriptionId);
                            }
                            arrayList2.add(b);
                        }
                    }
                }
            } catch (Throwable th) {
                tg4.g(th, true);
            }
        }
    }

    public static AccessibilityNodeInfo.AccessibilityAction i() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
    }

    public static float j(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getAxisVelocity(i);
    }

    public static void k(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
        accessibilityNodeInfo.getBoundsInWindow(rect);
    }

    public static CharSequence l(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getContainerTitle();
    }

    public static int m(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i, i2, i3);
    }

    public static int n(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i, i2, i3);
    }

    public static boolean o(Context context) {
        try {
            return context.getPackageManager().hasSystemFeature("android.hardware.telephony");
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean p(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isAccessibilityDataSensitive();
    }

    public static defpackage.p68 q(android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u4.q(android.content.Context):p68");
    }

    public static ArrayList r(Context context, int[] iArr) {
        int phoneCount;
        boolean z;
        List<SubscriptionInfo> list;
        int i;
        int simState;
        iArr[0] = 0;
        ArrayList arrayList = new ArrayList();
        if (o(context)) {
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
                                i3 = t(context, i2);
                            }
                            if (i3 >= 0) {
                                arrayList.add(c(telephonyManager, i3, i2, simState));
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
                                    arrayList.add(c(telephonyManager, subscriptionInfo.getSubscriptionId(), simSlotIndex, i));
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
                tg4.g(th, true);
                return null;
            }
        }
        return arrayList;
    }

    public static void s(fg0 fg0Var, Gainmap gainmap) {
        int i;
        int i2;
        int i3;
        if (gainmap.getGainmapContents().getConfig() == Bitmap.Config.ALPHA_8) {
            i = 1;
        } else {
            i = 0;
        }
        float[] gamma = gainmap.getGamma();
        if (gamma[0] == 1.0f && gamma[1] == 1.0f && gamma[2] == 1.0f) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (a(gamma) && a(gainmap.getRatioMax()) && a(gainmap.getRatioMin())) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        fg0Var.i(i, "uGainmapIsAlpha");
        fg0Var.i(i2, "uNoGamma");
        fg0Var.i(i3, "uSingleChannel");
        float[] ratioMin = gainmap.getRatioMin();
        fg0Var.h("uLogRatioMin", new float[]{(float) Math.log(ratioMin[0]), (float) Math.log(ratioMin[1]), (float) Math.log(ratioMin[2])});
        float[] ratioMax = gainmap.getRatioMax();
        fg0Var.h("uLogRatioMax", new float[]{(float) Math.log(ratioMax[0]), (float) Math.log(ratioMax[1]), (float) Math.log(ratioMax[2])});
        fg0Var.h("uEpsilonSdr", gainmap.getEpsilonSdr());
        fg0Var.h("uEpsilonHdr", gainmap.getEpsilonHdr());
        fg0Var.h("uGainmapGamma", gamma);
        fg0Var.g("uDisplayRatioHdr", gainmap.getDisplayRatioForFullHdr());
        fg0Var.g("uDisplayRatioSdr", gainmap.getMinDisplayRatioForHdrTransition());
        ncg.d();
    }

    public static int t(Context context, int i) {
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
