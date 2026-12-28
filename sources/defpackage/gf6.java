package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
public final class gf6 extends y6a {
    public final byte d;
    public final View e;

    public gf6(View view, byte b) {
        this.d = b;
        this.e = view;
    }

    @Override
    public final boolean a() {
        if (i() > 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        if (i() < h()) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(boolean z) {
        int i;
        int max;
        switch (this.d) {
            case 0:
                i = 5;
                break;
            default:
                i = 1;
                break;
        }
        if (z) {
            i *= -1;
        }
        int min = Math.min(h(), Math.max(0, i() + i));
        switch (this.d) {
            case 0:
                a7a a7aVar = ((if6) this.e).h;
                float f = min / 100.0f;
                a7aVar.y.o(true, f);
                a7aVar.setProgress(f);
                return;
            case 1:
                if (((pl8) this.e).s.j8 > 0 && (max = Math.max(0, Math.min(((pl8) this.e).s.j8 - 1, min))) != ((pl8) this.e).s.i8) {
                    pl8 pl8Var = (pl8) this.e;
                    pl8Var.r = pl8Var.s.i8;
                    ((pl8) this.e).s.i8 = max;
                    ((pl8) this.e).s.N();
                    ((pl8) this.e).invalidate();
                    int i2 = ((pl8) this.e).s.i8;
                    pl8 pl8Var2 = (pl8) this.e;
                    if (i2 != pl8Var2.r) {
                        pl8Var2.s.y1(1);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((cva) this.e).setOption(min);
                return;
        }
    }

    @Override
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(ki6.M0(2131754730, "AccDescrVideoQuality"));
                if (((pl8) this.e).s.j8 > 0) {
                    sb.append(", ");
                    sb.append(((pl8) this.e).s.i8 + 1);
                    sb.append(" / ");
                    sb.append(((pl8) this.e).s.j8);
                }
                sb.append(", ");
                sb.append(((pl8) this.e).h);
                sb.append(" – ");
                sb.append(((pl8) this.e).n);
                return sb.toString();
            case 2:
                cva cvaVar = (cva) this.e;
                int i = cvaVar.M;
                String[] strArr = cvaVar.J;
                if (i < strArr.length) {
                    return strArr[i];
                }
                return null;
            default:
                return super.d();
        }
    }

    @Override
    public final void e(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.d) {
            case 0:
                super.e(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setEnabled(true);
                return;
            default:
                super.e(view, accessibilityNodeInfo);
                return;
        }
    }

    public final int h() {
        switch (this.d) {
            case 0:
                return 100;
            case 1:
                return Math.max(0, ((pl8) this.e).s.j8 - 1);
            default:
                return ((cva) this.e).J.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return crh.c();
            case 1:
                return ((pl8) this.e).s.i8;
            default:
                return ((cva) this.e).M;
        }
    }

    @Override
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(ki6.M0(2131748507, null));
                sb.append(", ");
                int c = crh.c();
                if (c <= 0) {
                    sb.append(ki6.M0(2131748515, null));
                } else if (c >= 100) {
                    sb.append(ki6.M0(2131748514, null));
                } else {
                    sb.append(ki6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((if6) this.e).setContentDescription(sb);
                return;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                return;
        }
    }
}
