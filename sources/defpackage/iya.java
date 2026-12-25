package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class iya extends bf4 {
    public final d5b X;
    public final hya Y;
    public final a1b Z;

    public iya(a1b a1bVar, hya hyaVar) {
        super(100, false);
        this.Z = a1bVar;
        this.Y = hyaVar;
        this.X = new Object();
    }

    @Override
    public final d5b B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        zn9 adapter = this.Y.h.getAdapter();
        a1b a1bVar = this.Z;
        p0b[] p0bVarArr = a1bVar.i1;
        if (adapter == a1bVar.H && !p0bVarArr[5].a.isEmpty()) {
            document = ((qh7) p0bVarArr[5].a.get(i)).I0();
        } else {
            document = null;
        }
        d5b d5bVar = this.X;
        d5bVar.b = 100.0f;
        d5bVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize y = mk4.y(document.thumbs, 90, false, null, false);
            if (y != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
                d5bVar.a = i2;
                d5bVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    d5bVar.a = documentAttribute.w;
                    d5bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return d5bVar;
    }

    @Override
    public final void S(cm2 cm2Var, so9 so9Var, View view, v4 v4Var) {
        ob5 ob5Var;
        super.S(cm2Var, so9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            ob5Var = new ob5(collectionItemInfo);
        } else {
            ob5Var = null;
        }
        if (ob5Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) ob5Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override
    public final void y0(so9 so9Var, int[] iArr) {
        super.y0(so9Var, iArr);
        hya hyaVar = this.Y;
        int i = hyaVar.y;
        if (i != 0 && !a1b.m0(i)) {
            if (hyaVar.y == 1) {
                iArr[1] = Math.max(iArr[1], cn.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], e1b.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.H) {
            return 0;
        }
        return A();
    }
}
