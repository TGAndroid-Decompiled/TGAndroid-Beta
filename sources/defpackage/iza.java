package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class iza extends df4 {
    public final c6b X;
    public final hza Y;
    public final a2b Z;

    public iza(a2b a2bVar, hza hzaVar) {
        super(100, false);
        this.Z = a2bVar;
        this.Y = hzaVar;
        this.X = new Object();
    }

    @Override
    public final c6b B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        zo9 adapter = this.Y.h.getAdapter();
        a2b a2bVar = this.Z;
        p1b[] p1bVarArr = a2bVar.i1;
        if (adapter == a2bVar.H && !p1bVarArr[5].a.isEmpty()) {
            document = ((fi7) p1bVarArr[5].a.get(i)).I0();
        } else {
            document = null;
        }
        c6b c6bVar = this.X;
        c6bVar.b = 100.0f;
        c6bVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize y = ok4.y(document.thumbs, 90, false, null, false);
            if (y != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
                c6bVar.a = i2;
                c6bVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    c6bVar.a = documentAttribute.w;
                    c6bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return c6bVar;
    }

    @Override
    public final void S(em2 em2Var, sp9 sp9Var, View view, v4 v4Var) {
        qb5 qb5Var;
        super.S(em2Var, sp9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            qb5Var = new qb5(collectionItemInfo);
        } else {
            qb5Var = null;
        }
        if (qb5Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) qb5Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override
    public final void y0(sp9 sp9Var, int[] iArr) {
        super.y0(sp9Var, iArr);
        hza hzaVar = this.Y;
        int i = hzaVar.y;
        if (i != 0 && !a2b.m0(i)) {
            if (hzaVar.y == 1) {
                iArr[1] = Math.max(iArr[1], cn.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], e2b.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.H) {
            return 0;
        }
        return A();
    }
}
