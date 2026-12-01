package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class rec extends x84 {
    public final byte X;
    public final Object Y;

    public rec() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final pra B1(int i) {
        switch (this.X) {
            case 2:
                pra praVar = (pra) this.Y;
                praVar.b = 100.0f;
                praVar.a = 100.0f;
                return praVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(qi2 qi2Var, vc9 vc9Var, View view, v4 v4Var) {
        m25 m25Var;
        switch (this.X) {
            case 2:
                super.S(qi2Var, vc9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    m25Var = new m25(collectionItemInfo);
                } else {
                    m25Var = null;
                }
                if (m25Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) m25Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(qi2Var, vc9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(vc9 vc9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((tec) obj).i3) {
                    return gl.q.y;
                }
                return super.V0(vc9Var);
            case 1:
                if (((tec) obj).i3) {
                    return gl.q.y;
                }
                return super.V0(vc9Var);
            default:
                return super.V0(vc9Var);
        }
    }

    @Override
    public final void y0(vc9 vc9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(vc9Var, iArr);
                iArr[1] = Math.max(iArr[1], joa.a(1) << 1);
                return;
            default:
                super.y0(vc9Var, iArr);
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

    public rec(tec tecVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = tecVar;
    }
}
