package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
public final class sa6 extends k2a {
    public final byte d;
    public final View e;

    public sa6(View view, byte b) {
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
                m2a m2aVar = ((ua6) this.e).h;
                float f = min / 100.0f;
                m2aVar.y.o(true, f);
                m2aVar.setProgress(f);
                return;
            case 1:
                if (((og8) this.e).s.f8 > 0 && (max = Math.max(0, Math.min(((og8) this.e).s.f8 - 1, min))) != ((og8) this.e).s.e8) {
                    og8 og8Var = (og8) this.e;
                    og8Var.r = og8Var.s.e8;
                    ((og8) this.e).s.e8 = max;
                    ((og8) this.e).s.N();
                    ((og8) this.e).invalidate();
                    int i2 = ((og8) this.e).s.e8;
                    og8 og8Var2 = (og8) this.e;
                    if (i2 != og8Var2.r) {
                        og8Var2.s.x1(1);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((uqa) this.e).setOption(min);
                return;
        }
    }

    @Override
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(xd6.M0(2131754730, "AccDescrVideoQuality"));
                if (((og8) this.e).s.f8 > 0) {
                    sb.append(", ");
                    sb.append(((og8) this.e).s.e8 + 1);
                    sb.append(" / ");
                    sb.append(((og8) this.e).s.f8);
                }
                sb.append(", ");
                sb.append(((og8) this.e).h);
                sb.append(" – ");
                sb.append(((og8) this.e).n);
                return sb.toString();
            case 2:
                uqa uqaVar = (uqa) this.e;
                int i = uqaVar.J;
                String[] strArr = uqaVar.G;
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
                return Math.max(0, ((og8) this.e).s.f8 - 1);
            default:
                return ((uqa) this.e).G.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return oa6.c();
            case 1:
                return ((og8) this.e).s.e8;
            default:
                return ((uqa) this.e).J;
        }
    }

    @Override
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(xd6.M0(2131748614, null));
                sb.append(", ");
                int c = oa6.c();
                if (c <= 0) {
                    sb.append(xd6.M0(2131748622, null));
                } else if (c >= 100) {
                    sb.append(xd6.M0(2131748621, null));
                } else {
                    sb.append(xd6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((ua6) this.e).setContentDescription(sb);
                return;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                return;
        }
    }
}
