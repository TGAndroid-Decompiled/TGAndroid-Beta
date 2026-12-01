package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class tec extends w84 {
    public final byte X;
    public final Object Y;

    public tec() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final qra B1(int i) {
        switch (this.X) {
            case 2:
                qra qraVar = (qra) this.Y;
                qraVar.b = 100.0f;
                qraVar.a = 100.0f;
                return qraVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(qi2 qi2Var, wc9 wc9Var, View view, v4 v4Var) {
        l25 l25Var;
        switch (this.X) {
            case 2:
                super.S(qi2Var, wc9Var, view, v4Var);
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
                super.S(qi2Var, wc9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(wc9 wc9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((vec) obj).i3) {
                    return gl.q.y;
                }
                return super.V0(wc9Var);
            case 1:
                if (((vec) obj).i3) {
                    return gl.q.y;
                }
                return super.V0(wc9Var);
            default:
                return super.V0(wc9Var);
        }
    }

    @Override
    public final void y0(wc9 wc9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(wc9Var, iArr);
                iArr[1] = Math.max(iArr[1], koa.a(1) << 1);
                return;
            default:
                super.y0(wc9Var, iArr);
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

    public tec(vec vecVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = vecVar;
    }
}
