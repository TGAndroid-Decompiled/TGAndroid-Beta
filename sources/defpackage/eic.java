package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class eic extends z94 {
    public final byte X;
    public final Object Y;

    public eic() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final cva B1(int i) {
        switch (this.X) {
            case 2:
                cva cvaVar = (cva) this.Y;
                cvaVar.b = 100.0f;
                cvaVar.a = 100.0f;
                return cvaVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(mj2 mj2Var, fg9 fg9Var, View view, v4 v4Var) {
        a55 a55Var;
        switch (this.X) {
            case 2:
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
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(mj2Var, fg9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(fg9 fg9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((gic) obj).j3) {
                    return bm.q.y;
                }
                return super.V0(fg9Var);
            case 1:
                if (((gic) obj).j3) {
                    return bm.q.y;
                }
                return super.V0(fg9Var);
            default:
                return super.V0(fg9Var);
        }
    }

    @Override
    public final void y0(fg9 fg9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(fg9Var, iArr);
                iArr[1] = Math.max(iArr[1], pra.a(1) << 1);
                return;
            default:
                super.y0(fg9Var, iArr);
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

    public eic(gic gicVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = gicVar;
    }
}
