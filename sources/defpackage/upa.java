package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class upa extends pa4 {
    public final kwa X;
    public final tpa Y;
    public final tsa Z;

    public upa(tsa tsaVar, tpa tpaVar) {
        super(100, false);
        this.Z = tsaVar;
        this.Y = tpaVar;
        this.X = new Object();
    }

    @Override
    public final kwa B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        lg9 adapter = this.Y.h.getAdapter();
        tsa tsaVar = this.Z;
        isa[] isaVarArr = tsaVar.w1;
        if (adapter == tsaVar.R && !isaVarArr[5].a.isEmpty()) {
            document = ((db7) isaVarArr[5].a.get(i)).F0();
        } else {
            document = null;
        }
        kwa kwaVar = this.X;
        kwaVar.b = 100.0f;
        kwaVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize x = xf4.x(document.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                kwaVar.a = i2;
                kwaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    kwaVar.a = documentAttribute.w;
                    kwaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return kwaVar;
    }

    @Override
    public final void S(yj2 yj2Var, eh9 eh9Var, View view, v4 v4Var) {
        pv2 pv2Var;
        super.S(yj2Var, eh9Var, view, v4Var);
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
    public final void y0(eh9 eh9Var, int[] iArr) {
        super.y0(eh9Var, iArr);
        tpa tpaVar = this.Y;
        int i = tpaVar.F;
        if (i != 0 && !tsa.m0(i)) {
            if (tpaVar.F == 1) {
                iArr[1] = Math.max(iArr[1], bm.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], xsa.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
