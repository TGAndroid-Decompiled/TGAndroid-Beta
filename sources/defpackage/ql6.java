package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
public final class ql6 extends bga {
    public final byte d;
    public final View e;

    public ql6(View view, byte b) {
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
                dga dgaVar = ((sl6) this.e).h;
                float f = min / 100.0f;
                dgaVar.y.n(true, f);
                dgaVar.setProgress(f);
                return;
            case 1:
                if (((et8) this.e).s.j8 > 0 && (max = Math.max(0, Math.min(((et8) this.e).s.j8 - 1, min))) != ((et8) this.e).s.i8) {
                    et8 et8Var = (et8) this.e;
                    et8Var.r = et8Var.s.i8;
                    ((et8) this.e).s.i8 = max;
                    ((et8) this.e).s.O();
                    ((et8) this.e).invalidate();
                    int i2 = ((et8) this.e).s.i8;
                    et8 et8Var2 = (et8) this.e;
                    if (i2 != et8Var2.r) {
                        et8Var2.s.y1(1);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((m5b) this.e).setOption(min);
                return;
        }
    }

    @Override
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(uo6.M0(2131754730, "AccDescrVideoQuality"));
                if (((et8) this.e).s.j8 > 0) {
                    sb.append(", ");
                    sb.append(((et8) this.e).s.i8 + 1);
                    sb.append(" / ");
                    sb.append(((et8) this.e).s.j8);
                }
                sb.append(", ");
                sb.append(((et8) this.e).h);
                sb.append(" – ");
                sb.append(((et8) this.e).n);
                return sb.toString();
            case 2:
                m5b m5bVar = (m5b) this.e;
                int i = m5bVar.M;
                String[] strArr = m5bVar.J;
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
                return Math.max(0, ((et8) this.e).s.j8 - 1);
            default:
                return ((m5b) this.e).J.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return ml6.c();
            case 1:
                return ((et8) this.e).s.i8;
            default:
                return ((m5b) this.e).M;
        }
    }

    @Override
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(uo6.M0(2131748507, null));
                sb.append(", ");
                int c = ml6.c();
                if (c <= 0) {
                    sb.append(uo6.M0(2131748515, null));
                } else if (c >= 100) {
                    sb.append(uo6.M0(2131748514, null));
                } else {
                    sb.append(uo6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((sl6) this.e).setContentDescription(sb);
                return;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                return;
        }
    }
}
