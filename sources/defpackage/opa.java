package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class opa extends ma4 {
    public final ewa X;
    public final npa Y;
    public final nsa Z;

    public opa(nsa nsaVar, npa npaVar) {
        super(100, false);
        this.Z = nsaVar;
        this.Y = npaVar;
        this.X = new Object();
    }

    @Override
    public final ewa B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        fg9 adapter = this.Y.h.getAdapter();
        nsa nsaVar = this.Z;
        csa[] csaVarArr = nsaVar.w1;
        if (adapter == nsaVar.R && !csaVarArr[5].a.isEmpty()) {
            document = ((xa7) csaVarArr[5].a.get(i)).F0();
        } else {
            document = null;
        }
        ewa ewaVar = this.X;
        ewaVar.b = 100.0f;
        ewaVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize x = uf4.x(document.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                ewaVar.a = i2;
                ewaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    ewaVar.a = documentAttribute.w;
                    ewaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return ewaVar;
    }

    @Override
    public final void S(yj2 yj2Var, yg9 yg9Var, View view, v4 v4Var) {
        pv2 pv2Var;
        super.S(yj2Var, yg9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            pv2Var = new pv2(collectionItemInfo);
        } else {
            pv2Var = null;
        }
        if (pv2Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) pv2Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override
    public final void y0(yg9 yg9Var, int[] iArr) {
        super.y0(yg9Var, iArr);
        npa npaVar = this.Y;
        int i = npaVar.F;
        if (i != 0 && !nsa.m0(i)) {
            if (npaVar.F == 1) {
                iArr[1] = Math.max(iArr[1], bm.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], rsa.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
