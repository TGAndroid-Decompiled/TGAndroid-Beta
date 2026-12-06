package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rna extends v94 {
    public final fua X;
    public final qna Y;
    public final oqa Z;

    public rna(oqa oqaVar, qna qnaVar) {
        super(100, false);
        this.Z = oqaVar;
        this.Y = qnaVar;
        this.X = new Object();
    }

    @Override
    public final fua B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        ie9 adapter = this.Y.h.getAdapter();
        oqa oqaVar = this.Z;
        dqa[] dqaVarArr = oqaVar.w1;
        if (adapter == oqaVar.R && !dqaVarArr[5].a.isEmpty()) {
            document = ((k97) dqaVarArr[5].a.get(i)).F0();
        } else {
            document = null;
        }
        fua fuaVar = this.X;
        fuaVar.b = 100.0f;
        fuaVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize x = df4.x(document.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                fuaVar.a = i2;
                fuaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    fuaVar.a = documentAttribute.w;
                    fuaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return fuaVar;
    }

    @Override
    public final void S(ij2 ij2Var, bf9 bf9Var, View view, v4 v4Var) {
        v35 v35Var;
        super.S(ij2Var, bf9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            v35Var = new v35(collectionItemInfo, (byte) 2);
        } else {
            v35Var = null;
        }
        if (v35Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) v35Var.b;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override
    public final void y0(bf9 bf9Var, int[] iArr) {
        super.y0(bf9Var, iArr);
        qna qnaVar = this.Y;
        int i = qnaVar.F;
        if (i != 0 && !oqa.m0(i)) {
            if (qnaVar.F == 1) {
                iArr[1] = Math.max(iArr[1], ul.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], tqa.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
