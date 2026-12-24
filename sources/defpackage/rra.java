package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rra extends ma4 {
    public final jya X;
    public final qra Y;
    public final kua Z;

    public rra(kua kuaVar, qra qraVar) {
        super(100, false);
        this.Z = kuaVar;
        this.Y = qraVar;
        this.X = new Object();
    }

    @Override
    public final jya B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        gi9 adapter = this.Y.h.getAdapter();
        kua kuaVar = this.Z;
        zta[] ztaVarArr = kuaVar.f1;
        if (adapter == kuaVar.E && !ztaVarArr[5].a.isEmpty()) {
            document = ((fc7) ztaVarArr[5].a.get(i)).I0();
        } else {
            document = null;
        }
        jya jyaVar = this.X;
        jyaVar.b = 100.0f;
        jyaVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize y = uf4.y(document.thumbs, 90, false, null, false);
            if (y != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
                jyaVar.a = i2;
                jyaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    jyaVar.a = documentAttribute.w;
                    jyaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return jyaVar;
    }

    @Override
    public final void S(yj2 yj2Var, zi9 zi9Var, View view, v4 v4Var) {
        d65 d65Var;
        super.S(yj2Var, zi9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            d65Var = new d65(collectionItemInfo);
        } else {
            d65Var = null;
        }
        if (d65Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) d65Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override
    public final void y0(zi9 zi9Var, int[] iArr) {
        super.y0(zi9Var, iArr);
        qra qraVar = this.Y;
        int i = qraVar.y;
        if (i != 0 && !kua.m0(i)) {
            if (qraVar.y == 1) {
                iArr[1] = Math.max(iArr[1], bm.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], oua.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.E) {
            return 0;
        }
        return A();
    }
}
