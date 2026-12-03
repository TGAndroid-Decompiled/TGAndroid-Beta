package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vla extends r94 {
    public final fsa X;
    public final ula Y;
    public final toa Z;

    public vla(toa toaVar, ula ulaVar) {
        super(100, false);
        this.Z = toaVar;
        this.Y = ulaVar;
        this.X = new Object();
    }

    @Override
    public final fsa B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        rc9 adapter = this.Y.h.getAdapter();
        toa toaVar = this.Z;
        ioa[] ioaVarArr = toaVar.w1;
        if (adapter == toaVar.R && !ioaVarArr[5].a.isEmpty()) {
            document = ((s87) ioaVarArr[5].a.get(i)).F0();
        } else {
            document = null;
        }
        fsa fsaVar = this.X;
        fsaVar.b = 100.0f;
        fsaVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize x = pe4.x(document.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                fsaVar.a = i2;
                fsaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    fsaVar.a = documentAttribute.w;
                    fsaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return fsaVar;
    }

    @Override
    public final void S(dj2 dj2Var, ld9 ld9Var, View view, v4 v4Var) {
        uu2 uu2Var;
        super.S(dj2Var, ld9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            uu2Var = new uu2(collectionItemInfo);
        } else {
            uu2Var = null;
        }
        if (uu2Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) uu2Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override
    public final void y0(ld9 ld9Var, int[] iArr) {
        super.y0(ld9Var, iArr);
        ula ulaVar = this.Y;
        int i = ulaVar.F;
        if (i != 0 && !toa.j0(i)) {
            if (ulaVar.F == 1) {
                iArr[1] = Math.max(iArr[1], ol.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], yoa.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
