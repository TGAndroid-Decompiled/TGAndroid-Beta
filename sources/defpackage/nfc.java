package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class nfc extends r94 {
    public final byte X;
    public final Object Y;

    public nfc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final fsa B1(int i) {
        switch (this.X) {
            case 2:
                fsa fsaVar = (fsa) this.Y;
                fsaVar.b = 100.0f;
                fsaVar.a = 100.0f;
                return fsaVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(dj2 dj2Var, ld9 ld9Var, View view, v4 v4Var) {
        uu2 uu2Var;
        switch (this.X) {
            case 2:
                super.S(dj2Var, ld9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    uu2Var = new uu2(collectionItemInfo);
                } else {
                    uu2Var = null;
                }
                if (uu2Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) uu2Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(dj2Var, ld9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(ld9 ld9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((pfc) obj).i3) {
                    return ol.q.y;
                }
                return super.V0(ld9Var);
            case 1:
                if (((pfc) obj).i3) {
                    return ol.q.y;
                }
                return super.V0(ld9Var);
            default:
                return super.V0(ld9Var);
        }
    }

    @Override
    public final void y0(ld9 ld9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(ld9Var, iArr);
                iArr[1] = Math.max(iArr[1], yoa.a(1) << 1);
                return;
            default:
                super.y0(ld9Var, iArr);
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

    public nfc(pfc pfcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = pfcVar;
    }
}
