package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class cja extends t84 {
    public final kpa X;
    public final bja Y;
    public final zla Z;

    public cja(zla zlaVar, bja bjaVar) {
        super(100, false);
        this.Z = zlaVar;
        this.Y = bjaVar;
        this.X = new Object();
    }

    @Override
    public final kpa B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        aa9 adapter = this.Y.h.getAdapter();
        zla zlaVar = this.Z;
        ola[] olaVarArr = zlaVar.w1;
        if (adapter == zlaVar.R && !olaVarArr[5].a.isEmpty()) {
            document = ((s67) olaVarArr[5].a.get(i)).F0();
        } else {
            document = null;
        }
        kpa kpaVar = this.X;
        kpaVar.b = 100.0f;
        kpaVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize w = ad4.w(document.thumbs, 90, false, null, false);
            if (w != null && (i2 = w.w) != 0 && (i3 = w.h) != 0) {
                kpaVar.a = i2;
                kpaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    kpaVar.a = documentAttribute.w;
                    kpaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return kpaVar;
    }

    @Override
    public final void S(vi2 vi2Var, ua9 ua9Var, View view, v4 v4Var) {
        p15 p15Var;
        super.S(vi2Var, ua9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            p15Var = new p15(collectionItemInfo);
        } else {
            p15Var = null;
        }
        if (p15Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) p15Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override
    public final void y0(ua9 ua9Var, int[] iArr) {
        super.y0(ua9Var, iArr);
        bja bjaVar = this.Y;
        int i = bjaVar.F;
        if (i != 0 && !zla.j0(i)) {
            if (bjaVar.F == 1) {
                iArr[1] = Math.max(iArr[1], hm.L(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], ema.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
