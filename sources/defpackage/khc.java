package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class khc extends v94 {
    public final byte X;
    public final Object Y;

    public khc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final fua B1(int i) {
        switch (this.X) {
            case 2:
                fua fuaVar = (fua) this.Y;
                fuaVar.b = 100.0f;
                fuaVar.a = 100.0f;
                return fuaVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(ij2 ij2Var, bf9 bf9Var, View view, v4 v4Var) {
        v35 v35Var;
        switch (this.X) {
            case 2:
                super.S(ij2Var, bf9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    v35Var = new v35(collectionItemInfo, (byte) 2);
                } else {
                    v35Var = null;
                }
                if (v35Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) v35Var.b;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(ij2Var, bf9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(bf9 bf9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((mhc) obj).j3) {
                    return ul.q.y;
                }
                return super.V0(bf9Var);
            case 1:
                if (((mhc) obj).j3) {
                    return ul.q.y;
                }
                return super.V0(bf9Var);
            default:
                return super.V0(bf9Var);
        }
    }

    @Override
    public final void y0(bf9 bf9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(bf9Var, iArr);
                iArr[1] = Math.max(iArr[1], tqa.a(1) << 1);
                return;
            default:
                super.y0(bf9Var, iArr);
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

    public khc(mhc mhcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = mhcVar;
    }
}
