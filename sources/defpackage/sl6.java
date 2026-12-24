package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
public final class sl6 extends bha {
    public final byte d;
    public final View e;

    public sl6(View view, byte b) {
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
                dha dhaVar = ((ul6) this.e).h;
                float f = min / 100.0f;
                dhaVar.y.n(true, f);
                dhaVar.setProgress(f);
                return;
            case 1:
                if (((eu8) this.e).s.j8 > 0 && (max = Math.max(0, Math.min(((eu8) this.e).s.j8 - 1, min))) != ((eu8) this.e).s.i8) {
                    eu8 eu8Var = (eu8) this.e;
                    eu8Var.r = eu8Var.s.i8;
                    ((eu8) this.e).s.i8 = max;
                    ((eu8) this.e).s.O();
                    ((eu8) this.e).invalidate();
                    int i2 = ((eu8) this.e).s.i8;
                    eu8 eu8Var2 = (eu8) this.e;
                    if (i2 != eu8Var2.r) {
                        eu8Var2.s.y1(1);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((l6b) this.e).setOption(min);
                return;
        }
    }

    @Override
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(xo6.M0(2131754730, "AccDescrVideoQuality"));
                if (((eu8) this.e).s.j8 > 0) {
                    sb.append(", ");
                    sb.append(((eu8) this.e).s.i8 + 1);
                    sb.append(" / ");
                    sb.append(((eu8) this.e).s.j8);
                }
                sb.append(", ");
                sb.append(((eu8) this.e).h);
                sb.append(" – ");
                sb.append(((eu8) this.e).n);
                return sb.toString();
            case 2:
                l6b l6bVar = (l6b) this.e;
                int i = l6bVar.M;
                String[] strArr = l6bVar.J;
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
                return Math.max(0, ((eu8) this.e).s.j8 - 1);
            default:
                return ((l6b) this.e).J.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return ol6.c();
            case 1:
                return ((eu8) this.e).s.i8;
            default:
                return ((l6b) this.e).M;
        }
    }

    @Override
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(xo6.M0(2131748504, null));
                sb.append(", ");
                int c = ol6.c();
                if (c <= 0) {
                    sb.append(xo6.M0(2131748512, null));
                } else if (c >= 100) {
                    sb.append(xo6.M0(2131748511, null));
                } else {
                    sb.append(xo6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((ul6) this.e).setContentDescription(sb);
                return;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                return;
        }
    }
}
