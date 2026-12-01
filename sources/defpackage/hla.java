package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hla extends x84 {
    public final pra X;
    public final gla Y;
    public final eoa Z;

    public hla(eoa eoaVar, gla glaVar) {
        super(100, false);
        this.Z = eoaVar;
        this.Y = glaVar;
        this.X = new Object();
    }

    @Override
    public final pra B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        bc9 adapter = this.Y.h.getAdapter();
        eoa eoaVar = this.Z;
        tna[] tnaVarArr = eoaVar.w1;
        if (adapter == eoaVar.R && !tnaVarArr[5].a.isEmpty()) {
            document = ((a87) tnaVarArr[5].a.get(i)).F0();
        } else {
            document = null;
        }
        pra praVar = this.X;
        praVar.b = 100.0f;
        praVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize x = vd4.x(document.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                praVar.a = i2;
                praVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    praVar.a = documentAttribute.w;
                    praVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return praVar;
    }

    @Override
    public final void S(qi2 qi2Var, vc9 vc9Var, View view, v4 v4Var) {
        m25 m25Var;
        super.S(qi2Var, vc9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            m25Var = new m25(collectionItemInfo);
        } else {
            m25Var = null;
        }
        if (m25Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) m25Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override
    public final void y0(vc9 vc9Var, int[] iArr) {
        super.y0(vc9Var, iArr);
        gla glaVar = this.Y;
        int i = glaVar.F;
        if (i != 0 && !eoa.j0(i)) {
            if (glaVar.F == 1) {
                iArr[1] = Math.max(iArr[1], gl.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], joa.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
