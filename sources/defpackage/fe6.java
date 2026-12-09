package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
public final class fe6 extends p6a {
    public final byte d;
    public final View e;

    public fe6(View view, byte b) {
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
                r6a r6aVar = ((he6) this.e).h;
                float f = min / 100.0f;
                r6aVar.y.n(true, f);
                r6aVar.setProgress(f);
                return;
            case 1:
                if (((fl8) this.e).s.g8 > 0 && (max = Math.max(0, Math.min(((fl8) this.e).s.g8 - 1, min))) != ((fl8) this.e).s.f8) {
                    fl8 fl8Var = (fl8) this.e;
                    fl8Var.r = fl8Var.s.f8;
                    ((fl8) this.e).s.f8 = max;
                    ((fl8) this.e).s.O();
                    ((fl8) this.e).invalidate();
                    int i2 = ((fl8) this.e).s.f8;
                    fl8 fl8Var2 = (fl8) this.e;
                    if (i2 != fl8Var2.r) {
                        fl8Var2.s.x1(1);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((kva) this.e).setOption(min);
                return;
        }
    }

    @Override
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(kh6.M0(2131754730, "AccDescrVideoQuality"));
                if (((fl8) this.e).s.g8 > 0) {
                    sb.append(", ");
                    sb.append(((fl8) this.e).s.f8 + 1);
                    sb.append(" / ");
                    sb.append(((fl8) this.e).s.g8);
                }
                sb.append(", ");
                sb.append(((fl8) this.e).h);
                sb.append(" – ");
                sb.append(((fl8) this.e).n);
                return sb.toString();
            case 2:
                kva kvaVar = (kva) this.e;
                int i = kvaVar.J;
                String[] strArr = kvaVar.G;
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
                return Math.max(0, ((fl8) this.e).s.g8 - 1);
            default:
                return ((kva) this.e).G.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return be6.c();
            case 1:
                return ((fl8) this.e).s.f8;
            default:
                return ((kva) this.e).J;
        }
    }

    @Override
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(kh6.M0(2131748603, null));
                sb.append(", ");
                int c = be6.c();
                if (c <= 0) {
                    sb.append(kh6.M0(2131748611, null));
                } else if (c >= 100) {
                    sb.append(kh6.M0(2131748610, null));
                } else {
                    sb.append(kh6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((he6) this.e).setContentDescription(sb);
                return;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                return;
        }
    }
}
