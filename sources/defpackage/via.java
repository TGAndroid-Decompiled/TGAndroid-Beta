package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class via extends z74 {
    public final cpa X;
    public final uia Y;
    public final sla Z;

    public via(sla slaVar, uia uiaVar) {
        super(100, false);
        this.Z = slaVar;
        this.Y = uiaVar;
        this.X = new Object();
    }

    @Override
    public final cpa B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        r99 adapter = this.Y.h.getAdapter();
        sla slaVar = this.Z;
        hla[] hlaVarArr = slaVar.w1;
        if (adapter == slaVar.R && !hlaVarArr[5].a.isEmpty()) {
            document = ((y57) hlaVarArr[5].a.get(i)).F0();
        } else {
            document = null;
        }
        cpa cpaVar = this.X;
        cpaVar.b = 100.0f;
        cpaVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize x = tc4.x(document.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                cpaVar.a = i2;
                cpaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    cpaVar.a = documentAttribute.w;
                    cpaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return cpaVar;
    }

    @Override
    public final void S(wh2 wh2Var, ka9 ka9Var, View view, v4 v4Var) {
        t05 t05Var;
        super.S(wh2Var, ka9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            t05Var = new t05(collectionItemInfo);
        } else {
            t05Var = null;
        }
        if (t05Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) t05Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override
    public final void y0(ka9 ka9Var, int[] iArr) {
        super.y0(ka9Var, iArr);
        uia uiaVar = this.Y;
        int i = uiaVar.F;
        if (i != 0 && !sla.j0(i)) {
            if (uiaVar.F == 1) {
                iArr[1] = Math.max(iArr[1], gl.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], wla.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
