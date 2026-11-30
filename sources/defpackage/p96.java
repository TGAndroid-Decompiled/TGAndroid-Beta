package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
public final class p96 extends d1a {
    public final byte d;
    public final View e;

    public p96(View view, byte b) {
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
                f1a f1aVar = ((r96) this.e).h;
                float f = min / 100.0f;
                f1aVar.y.o(true, f);
                f1aVar.setProgress(f);
                return;
            case 1:
                if (((gf8) this.e).s.e8 > 0 && (max = Math.max(0, Math.min(((gf8) this.e).s.e8 - 1, min))) != ((gf8) this.e).s.d8) {
                    gf8 gf8Var = (gf8) this.e;
                    gf8Var.r = gf8Var.s.d8;
                    ((gf8) this.e).s.d8 = max;
                    ((gf8) this.e).s.N();
                    ((gf8) this.e).invalidate();
                    int i2 = ((gf8) this.e).s.d8;
                    gf8 gf8Var2 = (gf8) this.e;
                    if (i2 != gf8Var2.r) {
                        gf8Var2.s.x1(1);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((mpa) this.e).setOption(min);
                return;
        }
    }

    @Override
    public final CharSequence d() {
        switch (this.d) {
            case 1:
                StringBuilder sb = new StringBuilder(sc6.M0(2131754730, "AccDescrVideoQuality"));
                if (((gf8) this.e).s.e8 > 0) {
                    sb.append(", ");
                    sb.append(((gf8) this.e).s.d8 + 1);
                    sb.append(" / ");
                    sb.append(((gf8) this.e).s.e8);
                }
                sb.append(", ");
                sb.append(((gf8) this.e).h);
                sb.append(" – ");
                sb.append(((gf8) this.e).n);
                return sb.toString();
            case 2:
                mpa mpaVar = (mpa) this.e;
                int i = mpaVar.J;
                String[] strArr = mpaVar.G;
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
                return Math.max(0, ((gf8) this.e).s.e8 - 1);
            default:
                return ((mpa) this.e).G.length - 1;
        }
    }

    public final int i() {
        switch (this.d) {
            case 0:
                return l96.c();
            case 1:
                return ((gf8) this.e).s.d8;
            default:
                return ((mpa) this.e).J;
        }
    }

    @Override
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 0:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                StringBuilder sb = new StringBuilder(sc6.M0(2131748614, null));
                sb.append(", ");
                int c = l96.c();
                if (c <= 0) {
                    sb.append(sc6.M0(2131748622, null));
                } else if (c >= 100) {
                    sb.append(sc6.M0(2131748621, null));
                } else {
                    sb.append(sc6.a0(null, null, 2131754844, Integer.valueOf(Math.round(c))));
                }
                accessibilityEvent.setContentDescription(sb);
                ((r96) this.e).setContentDescription(sb);
                return;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                return;
        }
    }
}
