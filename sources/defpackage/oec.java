package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class oec extends w84 {
    public final byte X;
    public final Object Y;

    public oec() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final mra B1(int i) {
        switch (this.X) {
            case 2:
                mra mraVar = (mra) this.Y;
                mraVar.b = 100.0f;
                mraVar.a = 100.0f;
                return mraVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(qi2 qi2Var, sc9 sc9Var, View view, v4 v4Var) {
        l25 l25Var;
        switch (this.X) {
            case 2:
                super.S(qi2Var, sc9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    l25Var = new l25(collectionItemInfo);
                } else {
                    l25Var = null;
                }
                if (l25Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) l25Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(qi2Var, sc9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(sc9 sc9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((qec) obj).i3) {
                    return gl.q.y;
                }
                return super.V0(sc9Var);
            case 1:
                if (((qec) obj).i3) {
                    return gl.q.y;
                }
                return super.V0(sc9Var);
            default:
                return super.V0(sc9Var);
        }
    }

    @Override
    public final void y0(sc9 sc9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(sc9Var, iArr);
                iArr[1] = Math.max(iArr[1], goa.a(1) << 1);
                return;
            default:
                super.y0(sc9Var, iArr);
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

    public oec(qec qecVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = qecVar;
    }
}
