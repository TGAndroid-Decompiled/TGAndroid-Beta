package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rpa extends oa4 {
    public final hwa X;
    public final qpa Y;
    public final qsa Z;

    public rpa(qsa qsaVar, qpa qpaVar) {
        super(100, false);
        this.Z = qsaVar;
        this.Y = qpaVar;
        this.X = new Object();
    }

    @Override
    public final hwa B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        ig9 adapter = this.Y.h.getAdapter();
        qsa qsaVar = this.Z;
        fsa[] fsaVarArr = qsaVar.w1;
        if (adapter == qsaVar.R && !fsaVarArr[5].a.isEmpty()) {
            document = ((ab7) fsaVarArr[5].a.get(i)).F0();
        } else {
            document = null;
        }
        hwa hwaVar = this.X;
        hwaVar.b = 100.0f;
        hwaVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize x = wf4.x(document.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                hwaVar.a = i2;
                hwaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    hwaVar.a = documentAttribute.w;
                    hwaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return hwaVar;
    }

    @Override
    public final void S(yj2 yj2Var, bh9 bh9Var, View view, v4 v4Var) {
        pv2 pv2Var;
        super.S(yj2Var, bh9Var, view, v4Var);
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
    public final void y0(bh9 bh9Var, int[] iArr) {
        super.y0(bh9Var, iArr);
        qpa qpaVar = this.Y;
        int i = qpaVar.F;
        if (i != 0 && !qsa.m0(i)) {
            if (qpaVar.F == 1) {
                iArr[1] = Math.max(iArr[1], bm.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], usa.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
