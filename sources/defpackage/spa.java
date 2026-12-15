package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class spa extends pa4 {
    public final iwa X;
    public final rpa Y;
    public final rsa Z;

    public spa(rsa rsaVar, rpa rpaVar) {
        super(100, false);
        this.Z = rsaVar;
        this.Y = rpaVar;
        this.X = new Object();
    }

    @Override
    public final iwa B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        jg9 adapter = this.Y.h.getAdapter();
        rsa rsaVar = this.Z;
        gsa[] gsaVarArr = rsaVar.w1;
        if (adapter == rsaVar.R && !gsaVarArr[5].a.isEmpty()) {
            document = ((bb7) gsaVarArr[5].a.get(i)).F0();
        } else {
            document = null;
        }
        iwa iwaVar = this.X;
        iwaVar.b = 100.0f;
        iwaVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize x = xf4.x(document.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                iwaVar.a = i2;
                iwaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    iwaVar.a = documentAttribute.w;
                    iwaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return iwaVar;
    }

    @Override
    public final void S(yj2 yj2Var, ch9 ch9Var, View view, v4 v4Var) {
        pv2 pv2Var;
        super.S(yj2Var, ch9Var, view, v4Var);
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
    public final void y0(ch9 ch9Var, int[] iArr) {
        super.y0(ch9Var, iArr);
        rpa rpaVar = this.Y;
        int i = rpaVar.F;
        if (i != 0 && !rsa.m0(i)) {
            if (rpaVar.F == 1) {
                iArr[1] = Math.max(iArr[1], bm.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], vsa.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
