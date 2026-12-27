package defpackage;

import android.content.Intent;
import android.credentials.CreateCredentialException;
import android.credentials.CreateCredentialResponse;
import android.credentials.Credential;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
public abstract class u4 {
    public static boolean a(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        if (f != f2 || f2 != fArr[2]) {
            return false;
        }
        return true;
    }

    public static n53 b(Intent intent) {
        CreateCredentialException serializableExtra = intent.getSerializableExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION", CreateCredentialException.class);
        if (serializableExtra == null) {
            return null;
        }
        String type = serializableExtra.getType();
        type.getClass();
        return zlg.a(serializableExtra.getMessage(), type);
    }

    public static v53 c(String str, Intent intent) {
        CreateCredentialResponse createCredentialResponse = (CreateCredentialResponse) intent.getParcelableExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE", CreateCredentialResponse.class);
        if (createCredentialResponse == null) {
            return null;
        }
        Bundle data = createCredentialResponse.getData();
        data.getClass();
        return qng.a(str, data);
    }

    public static r45 d(Intent intent) {
        intent.getClass();
        GetCredentialException serializableExtra = intent.getSerializableExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION", GetCredentialException.class);
        if (serializableExtra == null) {
            return null;
        }
        String type = serializableExtra.getType();
        type.getClass();
        return zlg.b(serializableExtra.getMessage(), type);
    }

    public static u45 e(Intent intent) {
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
        return new u45(oog.a(type, data));
    }

    public static AccessibilityNodeInfo.AccessibilityAction f() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
    }

    public static float g(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getAxisVelocity(i);
    }

    public static void h(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
        accessibilityNodeInfo.getBoundsInWindow(rect);
    }

    public static CharSequence i(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getContainerTitle();
    }

    public static int j(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i, i2, i3);
    }

    public static int k(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i, i2, i3);
    }

    public static boolean l(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isAccessibilityDataSensitive();
    }

    public static void m(yg0 yg0Var, Gainmap gainmap) {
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
        yg0Var.i(i, "uGainmapIsAlpha");
        yg0Var.i(i2, "uNoGamma");
        yg0Var.i(i3, "uSingleChannel");
        float[] ratioMin = gainmap.getRatioMin();
        yg0Var.h("uLogRatioMin", new float[]{(float) Math.log(ratioMin[0]), (float) Math.log(ratioMin[1]), (float) Math.log(ratioMin[2])});
        float[] ratioMax = gainmap.getRatioMax();
        yg0Var.h("uLogRatioMax", new float[]{(float) Math.log(ratioMax[0]), (float) Math.log(ratioMax[1]), (float) Math.log(ratioMax[2])});
        yg0Var.h("uEpsilonSdr", gainmap.getEpsilonSdr());
        yg0Var.h("uEpsilonHdr", gainmap.getEpsilonHdr());
        yg0Var.h("uGainmapGamma", gamma);
        yg0Var.g("uDisplayRatioHdr", gainmap.getDisplayRatioForFullHdr());
        yg0Var.g("uDisplayRatioSdr", gainmap.getMinDisplayRatioForHdrTransition());
        ylf.d();
    }
}
