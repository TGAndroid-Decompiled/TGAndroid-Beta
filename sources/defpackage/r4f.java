package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class r4f extends hb4 {
    public final byte X;
    public final Object Y;

    public r4f() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final uua B1(int i) {
        switch (this.X) {
            case 2:
                uua uuaVar = (uua) this.Y;
                uuaVar.b = 100.0f;
                uuaVar.a = 100.0f;
                return uuaVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(ij2 ij2Var, hg9 hg9Var, View view, v4 v4Var) {
        i75 i75Var;
        switch (this.X) {
            case 2:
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
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(ij2Var, hg9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(hg9 hg9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((t4f) obj).l3) {
                    return nm.q.y;
                }
                return super.V0(hg9Var);
            case 1:
                if (((t4f) obj).l3) {
                    return nm.q.y;
                }
                return super.V0(hg9Var);
            default:
                return super.V0(hg9Var);
        }
    }

    @Override
    public final void y0(hg9 hg9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(hg9Var, iArr);
                iArr[1] = Math.max(iArr[1], yqa.a(1) << 1);
                return;
            default:
                super.y0(hg9Var, iArr);
                return;
        }
    }

    @Override
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    public r4f(t4f t4fVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = t4fVar;
    }
}
