package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class poa extends hb4 {
    public final uua X;
    public final ooa Y;
    public final uqa Z;

    public poa(uqa uqaVar, ooa ooaVar) {
        super(100, false);
        this.Z = uqaVar;
        this.Y = ooaVar;
        this.X = new Object();
    }

    @Override
    public final uua B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        of9 adapter = this.Y.h.getAdapter();
        uqa uqaVar = this.Z;
        kqa[] kqaVarArr = uqaVar.i1;
        if (adapter == uqaVar.H && !kqaVarArr[5].a.isEmpty()) {
            document = ((xa7) kqaVarArr[5].a.get(i)).I0();
        } else {
            document = null;
        }
        uua uuaVar = this.X;
        uuaVar.b = 100.0f;
        uuaVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize y = og4.y(document.thumbs, 90, false, null, false);
            if (y != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
                uuaVar.a = i2;
                uuaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    uuaVar.a = documentAttribute.w;
                    uuaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return uuaVar;
    }

    @Override
    public final void S(ij2 ij2Var, hg9 hg9Var, View view, v4 v4Var) {
        i75 i75Var;
        super.S(ij2Var, hg9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            i75Var = new i75(collectionItemInfo, (byte) 3);
        } else {
            i75Var = null;
        }
        if (i75Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) i75Var.b;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override
    public final void y0(hg9 hg9Var, int[] iArr) {
        super.y0(hg9Var, iArr);
        ooa ooaVar = this.Y;
        int i = ooaVar.y;
        if (i != 0 && !uqa.n0(i)) {
            if (ooaVar.y == 1) {
                iArr[1] = Math.max(iArr[1], nm.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], yqa.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.H) {
            return 0;
        }
        return A();
    }
}
