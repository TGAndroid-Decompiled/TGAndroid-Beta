package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ela extends w84 {
    public final mra X;
    public final dla Y;
    public final coa Z;

    public ela(coa coaVar, dla dlaVar) {
        super(100, false);
        this.Z = coaVar;
        this.Y = dlaVar;
        this.X = new Object();
    }

    @Override
    public final mra B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        yb9 adapter = this.Y.h.getAdapter();
        coa coaVar = this.Z;
        rna[] rnaVarArr = coaVar.w1;
        if (adapter == coaVar.R && !rnaVarArr[5].a.isEmpty()) {
            document = ((z77) rnaVarArr[5].a.get(i)).F0();
        } else {
            document = null;
        }
        mra mraVar = this.X;
        mraVar.b = 100.0f;
        mraVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize x = ud4.x(document.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                mraVar.a = i2;
                mraVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    mraVar.a = documentAttribute.w;
                    mraVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return mraVar;
    }

    @Override
    public final void S(qi2 qi2Var, sc9 sc9Var, View view, v4 v4Var) {
        l25 l25Var;
        super.S(qi2Var, sc9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            l25Var = new l25(collectionItemInfo);
        } else {
            l25Var = null;
        }
        if (l25Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) l25Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override
    public final void y0(sc9 sc9Var, int[] iArr) {
        super.y0(sc9Var, iArr);
        dla dlaVar = this.Y;
        int i = dlaVar.F;
        if (i != 0 && !coa.j0(i)) {
            if (dlaVar.F == 1) {
                iArr[1] = Math.max(iArr[1], gl.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], goa.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
