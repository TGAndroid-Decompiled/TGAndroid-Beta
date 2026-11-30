package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class mdc extends b84 {
    public final byte X;
    public final Object Y;

    public mdc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final jqa B1(int i) {
        switch (this.X) {
            case 2:
                jqa jqaVar = (jqa) this.Y;
                jqaVar.b = 100.0f;
                jqaVar.a = 100.0f;
                return jqaVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(xh2 xh2Var, rb9 rb9Var, View view, v4 v4Var) {
        o15 o15Var;
        switch (this.X) {
            case 2:
                super.S(xh2Var, rb9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    o15Var = new o15(collectionItemInfo);
                } else {
                    o15Var = null;
                }
                if (o15Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) o15Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(xh2Var, rb9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(rb9 rb9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((odc) obj).i3) {
                    return hl.q.y;
                }
                return super.V0(rb9Var);
            case 1:
                if (((odc) obj).i3) {
                    return hl.q.y;
                }
                return super.V0(rb9Var);
            default:
                return super.V0(rb9Var);
        }
    }

    @Override
    public final void y0(rb9 rb9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(rb9Var, iArr);
                iArr[1] = Math.max(iArr[1], dna.a(1) << 1);
                return;
            default:
                super.y0(rb9Var, iArr);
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

    public mdc(odc odcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = odcVar;
    }
}
