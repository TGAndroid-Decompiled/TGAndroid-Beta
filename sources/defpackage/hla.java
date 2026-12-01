package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hla extends w84 {
    public final qra X;
    public final gla Y;
    public final foa Z;

    public hla(foa foaVar, gla glaVar) {
        super(100, false);
        this.Z = foaVar;
        this.Y = glaVar;
        this.X = new Object();
    }

    @Override
    public final qra B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        cc9 adapter = this.Y.h.getAdapter();
        foa foaVar = this.Z;
        una[] unaVarArr = foaVar.w1;
        if (adapter == foaVar.R && !unaVarArr[5].a.isEmpty()) {
            document = ((z77) unaVarArr[5].a.get(i)).F0();
        } else {
            document = null;
        }
        qra qraVar = this.X;
        qraVar.b = 100.0f;
        qraVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize x = ud4.x(document.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                qraVar.a = i2;
                qraVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    qraVar.a = documentAttribute.w;
                    qraVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return qraVar;
    }

    @Override
    public final void S(qi2 qi2Var, wc9 wc9Var, View view, v4 v4Var) {
        l25 l25Var;
        super.S(qi2Var, wc9Var, view, v4Var);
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
    public final void y0(wc9 wc9Var, int[] iArr) {
        super.y0(wc9Var, iArr);
        gla glaVar = this.Y;
        int i = glaVar.F;
        if (i != 0 && !foa.j0(i)) {
            if (glaVar.F == 1) {
                iArr[1] = Math.max(iArr[1], gl.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], koa.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
