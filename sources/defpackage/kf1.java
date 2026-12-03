package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class kf1 extends e {
    public jf1 a;
    public jf1 b;
    public r7 c;
    public stb d;

    public final void Z() {
        String str;
        TLRPC.User f = ygc.h(this.currentAccount).f();
        if (f != null && this.b.getText() != null && this.a.getText() != null) {
            String obj = this.a.getText().toString();
            String obj2 = this.b.getText().toString();
            String str2 = f.first_name;
            if (str2 == null || !str2.equals(obj) || (str = f.last_name) == null || !str.equals(obj2)) {
                TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                updateprofile.flags = 3;
                updateprofile.first_name = obj;
                f.first_name = obj;
                updateprofile.last_name = obj2;
                f.last_name = obj2;
                TLRPC.User X1 = ah7.s1(this.currentAccount).X1(Long.valueOf(ygc.h(this.currentAccount).e()));
                if (X1 != null) {
                    X1.first_name = updateprofile.first_name;
                    X1.last_name = updateprofile.last_name;
                }
                ygc.h(this.currentAccount).u(true);
                es7.f(this.currentAccount).k(es7.j0, new Object[0]);
                es7.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateprofile, new og2((byte) 0));
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        stb stbVar = this.d;
        uub.l(this.actionBar, 3, wtb.f8, stbVar);
        uub.l(this.actionBar, 1, wtb.v8, stbVar);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(qf6.M0(2131751221, null));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 18));
        this.c = this.actionBar.w().h(1, 2131231248, pl.M(56.0f), qf6.M0(2131751311, null));
        TLRPC.User X1 = ah7.s1(this.currentAccount).X1(Long.valueOf(ygc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = ygc.h(this.currentAccount).f();
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ((LinearLayout) this.fragmentView).setOrientation(1);
        this.fragmentView.setOnTouchListener(new p8((byte) 22));
        jf1 jf1Var = new jf1(this, context, (byte) 0);
        this.a = jf1Var;
        jf1Var.setTextSize(1, 18.0f);
        jf1 jf1Var2 = this.a;
        int i3 = wtb.H6;
        uub.D(jf1Var2, i3, stbVar);
        jf1 jf1Var3 = this.a;
        int i4 = wtb.G6;
        uub.X(jf1Var3, i4, stbVar);
        this.a.setBackgroundDrawable(null);
        jf1 jf1Var4 = this.a;
        int i5 = wtb.k6;
        int i6 = wtb.l6;
        int i7 = wtb.p7;
        uub.F(jf1Var4, i5, i6, i7, stbVar);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setSingleLine(true);
        jf1 jf1Var5 = this.a;
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        jf1Var5.setGravity(i);
        this.a.setInputType(49152);
        this.a.setImeOptions(5);
        this.a.setHint(qf6.M0(2131750646, null));
        uub.v(this.a, i4, stbVar);
        this.a.setCursorSize(pl.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout.addView(this.a, sye.k(24.0f, 24.0f, 24.0f, 0.0f, -1, 36));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final kf1 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i8, KeyEvent keyEvent) {
                byte b = r2;
                kf1 kf1Var = this.b;
                switch (b) {
                    case 0:
                        if (i8 != 5) {
                            return false;
                        }
                        kf1Var.b.requestFocus();
                        jf1 jf1Var6 = kf1Var.b;
                        jf1Var6.setSelection(jf1Var6.length());
                        return true;
                    default:
                        if (i8 != 6) {
                            return false;
                        }
                        kf1Var.c.performClick();
                        return true;
                }
            }
        });
        jf1 jf1Var6 = new jf1(this, context, (byte) 1);
        this.b = jf1Var6;
        jf1Var6.setTextSize(1, 18.0f);
        uub.D(this.b, i3, stbVar);
        uub.X(this.b, i4, stbVar);
        this.b.setBackgroundDrawable(null);
        uub.F(this.b, i5, i6, i7, stbVar);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setSingleLine(true);
        jf1 jf1Var7 = this.b;
        if (qf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        jf1Var7.setGravity(i2);
        this.b.setInputType(49152);
        this.b.setImeOptions(6);
        this.b.setHint(qf6.M0(2131748775, null));
        uub.v(this.b, i4, stbVar);
        this.b.setCursorSize(pl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        linearLayout.addView(this.b, sye.k(24.0f, 16.0f, 24.0f, 0.0f, -1, 36));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final kf1 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i8, KeyEvent keyEvent) {
                byte b = r2;
                kf1 kf1Var = this.b;
                switch (b) {
                    case 0:
                        if (i8 != 5) {
                            return false;
                        }
                        kf1Var.b.requestFocus();
                        jf1 jf1Var62 = kf1Var.b;
                        jf1Var62.setSelection(jf1Var62.length());
                        return true;
                    default:
                        if (i8 != 6) {
                            return false;
                        }
                        kf1Var.c.performClick();
                        return true;
                }
            }
        });
        if (X1 != null) {
            this.a.setText(X1.first_name);
            jf1 jf1Var8 = this.a;
            jf1Var8.setSelection(jf1Var8.length());
            this.b.setText(X1.last_name);
        }
        return this.fragmentView;
    }

    @Override
    public final stb getResourceProvider() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        jf1 jf1Var = this.a;
        int i = wtb.k6;
        arrayList.add(new wub(jf1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        jf1 jf1Var2 = this.a;
        int i2 = wtb.l6;
        arrayList.add(new wub(jf1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.b, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.b, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        return arrayList;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!ah7.e1().getBoolean("view_animations", true)) {
            this.a.requestFocus();
            pl.G3(this.a);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            pl.f3(new ts0(this, (byte) 24), 100L);
        }
    }
}
