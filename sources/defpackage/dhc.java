package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class dhc extends r94 {
    public final byte X;
    public final Object Y;

    public dhc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final sta B1(int i) {
        switch (this.X) {
            case 2:
                sta staVar = (sta) this.Y;
                staVar.b = 100.0f;
                staVar.a = 100.0f;
                return staVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(dj2 dj2Var, re9 re9Var, View view, v4 v4Var) {
        p35 p35Var;
        switch (this.X) {
            case 2:
                super.S(dj2Var, re9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    p35Var = new p35(collectionItemInfo);
                } else {
                    p35Var = null;
                }
                if (p35Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) p35Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(dj2Var, re9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(re9 re9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((fhc) obj).i3) {
                    return pl.q.y;
                }
                return super.V0(re9Var);
            case 1:
                if (((fhc) obj).i3) {
                    return pl.q.y;
                }
                return super.V0(re9Var);
            default:
                return super.V0(re9Var);
        }
    }

    @Override
    public final void y0(re9 re9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(re9Var, iArr);
                iArr[1] = Math.max(iArr[1], gqa.a(1) << 1);
                return;
            default:
                super.y0(re9Var, iArr);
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

    public dhc(fhc fhcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = fhcVar;
    }
}
