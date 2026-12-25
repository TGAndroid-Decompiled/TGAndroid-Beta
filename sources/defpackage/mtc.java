package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class mtc extends bf4 {
    public final byte X;
    public final Object Y;

    public mtc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final d5b B1(int i) {
        switch (this.X) {
            case 2:
                d5b d5bVar = (d5b) this.Y;
                d5bVar.b = 100.0f;
                d5bVar.a = 100.0f;
                return d5bVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(cm2 cm2Var, so9 so9Var, View view, v4 v4Var) {
        ob5 ob5Var;
        switch (this.X) {
            case 2:
                super.S(cm2Var, so9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    ob5Var = new ob5(collectionItemInfo);
                } else {
                    ob5Var = null;
                }
                if (ob5Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) ob5Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(cm2Var, so9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(so9 so9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((ptc) obj).l3) {
                    return cn.q.y;
                }
                return super.V0(so9Var);
            case 1:
                if (((ptc) obj).l3) {
                    return cn.q.y;
                }
                return super.V0(so9Var);
            default:
                return super.V0(so9Var);
        }
    }

    @Override
    public final void y0(so9 so9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(so9Var, iArr);
                iArr[1] = Math.max(iArr[1], e1b.a(1) << 1);
                return;
            default:
                super.y0(so9Var, iArr);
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

    public mtc(ptc ptcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = ptcVar;
    }
}
