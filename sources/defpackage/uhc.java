package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class uhc extends y94 {
    public final byte X;
    public final Object Y;

    public uhc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new Object();
    }

    @Override
    public final wua B1(int i) {
        switch (this.X) {
            case 2:
                wua wuaVar = (wua) this.Y;
                wuaVar.b = 100.0f;
                wuaVar.a = 100.0f;
                return wuaVar;
            default:
                return super.B1(i);
        }
    }

    @Override
    public final void S(mj2 mj2Var, wf9 wf9Var, View view, v4 v4Var) {
        a55 a55Var;
        switch (this.X) {
            case 2:
                super.S(mj2Var, wf9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                if (collectionItemInfo != null) {
                    a55Var = new a55(collectionItemInfo);
                } else {
                    a55Var = null;
                }
                if (a55Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) a55Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        return;
                    }
                    return;
                }
                return;
            default:
                super.S(mj2Var, wf9Var, view, v4Var);
                return;
        }
    }

    @Override
    public final int V0(wf9 wf9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (((whc) obj).j3) {
                    return am.q.y;
                }
                return super.V0(wf9Var);
            case 1:
                if (((whc) obj).j3) {
                    return am.q.y;
                }
                return super.V0(wf9Var);
            default:
                return super.V0(wf9Var);
        }
    }

    @Override
    public final void y0(wf9 wf9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(wf9Var, iArr);
                iArr[1] = Math.max(iArr[1], ira.a(1) << 1);
                return;
            default:
                super.y0(wf9Var, iArr);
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

    public uhc(whc whcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = whcVar;
    }
}
