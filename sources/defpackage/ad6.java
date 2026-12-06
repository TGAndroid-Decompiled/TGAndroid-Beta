package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
public final class ad6 extends v5a {
    public final byte d;
    public final View e;

    public ad6(View view, byte b) {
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
                x5a x5aVar = ((cd6) this.e).h;
                float f = min / 100.0f;
                x5aVar.y.n(true, f);
                x5aVar.setProgress(f);
                return;
            case 1:
                if (((yj8) this.e).s.f8 > 0 && (max = Math.max(0, Math.min(((yj8) this.e).s.f8 - 1, min))) != ((yj8) this.e).s.e8) {
                    yj8 yj8Var = (yj8) this.e;
                    yj8Var.r = yj8Var.s.e8;
                    ((yj8) this.e).s.e8 = max;
                    ((yj8) this.e).s.O();
                    ((yj8) this.e).invalidate();
                    int i2 = ((yj8) this.e).s.e8;
                    yj8 yj8Var2 = (yj8) this.e;
                    if (i2 != yj8Var2.r) {
                        yj8Var2.s.x1(1);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((nua) this.e).setOption(min);
                return;
        }
    }

    @Override
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(fg6.M0(2131754730, "AccDescrVideoQuality"));
                if (((yj8) this.e).s.f8 > 0) {
                    sb.append(", ");
                    sb.append(((yj8) this.e).s.e8 + 1);
                    sb.append(" / ");
                    sb.append(((yj8) this.e).s.f8);
                }
                sb.append(", ");
                sb.append(((yj8) this.e).h);
                sb.append(" – ");
                sb.append(((yj8) this.e).n);
                return sb.toString();
            case 2:
                nua nuaVar = (nua) this.e;
                int i = nuaVar.J;
                String[] strArr = nuaVar.G;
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
                return Math.max(0, ((yj8) this.e).s.f8 - 1);
            default:
                return ((nua) this.e).G.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return wc6.c();
            case 1:
                return ((yj8) this.e).s.e8;
            default:
                return ((nua) this.e).J;
        }
    }

    @Override
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(fg6.M0(2131748612, null));
                sb.append(", ");
                int c = wc6.c();
                if (c <= 0) {
                    sb.append(fg6.M0(2131748620, null));
                } else if (c >= 100) {
                    sb.append(fg6.M0(2131748619, null));
                } else {
                    sb.append(fg6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((cd6) this.e).setContentDescription(sb);
                return;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                return;
        }
    }
}
