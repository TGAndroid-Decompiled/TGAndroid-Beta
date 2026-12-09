package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class moa extends z94 {
    public final cva X;
    public final loa Y;
    public final kra Z;

    public moa(kra kraVar, loa loaVar) {
        super(100, false);
        this.Z = kraVar;
        this.Y = loaVar;
        this.X = new Object();
    }

    @Override
    public final cva B1(int i) {
        TLRPC.Document document;
        int i2;
        int i3;
        mf9 adapter = this.Y.h.getAdapter();
        kra kraVar = this.Z;
        zqa[] zqaVarArr = kraVar.w1;
        if (adapter == kraVar.R && !zqaVarArr[5].a.isEmpty()) {
            document = ((pa7) zqaVarArr[5].a.get(i)).F0();
        } else {
            document = null;
        }
        cva cvaVar = this.X;
        cvaVar.b = 100.0f;
        cvaVar.a = 100.0f;
        if (document != null) {
            TLRPC.PhotoSize x = hf4.x(document.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                cvaVar.a = i2;
                cvaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    cvaVar.a = documentAttribute.w;
                    cvaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return cvaVar;
    }

    @Override
    public final void S(mj2 mj2Var, fg9 fg9Var, View view, v4 v4Var) {
        a55 a55Var;
        super.S(mj2Var, fg9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            a55Var = new a55(collectionItemInfo, (byte) 2);
        } else {
            a55Var = null;
        }
        if (a55Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) a55Var.b;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override
    public final void y0(fg9 fg9Var, int[] iArr) {
        super.y0(fg9Var, iArr);
        loa loaVar = this.Y;
        int i = loaVar.F;
        if (i != 0 && !kra.m0(i)) {
            if (loaVar.F == 1) {
                iArr[1] = Math.max(iArr[1], bm.M(56.0f) << 1);
                return;
            }
            return;
        }
        iArr[1] = Math.max(iArr[1], pra.a(1) << 1);
    }

    @Override
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
