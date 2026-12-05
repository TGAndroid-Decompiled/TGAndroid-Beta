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
public final class jf1 extends e {
    public if1 a;
    public if1 b;
    public s7 c;
    public hvb d;

    public final void Z() {
        String str;
        TLRPC.User f = nic.h(this.currentAccount).f();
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
                TLRPC.User X1 = kh7.s1(this.currentAccount).X1(Long.valueOf(nic.h(this.currentAccount).e()));
                if (X1 != null) {
                    X1.first_name = updateprofile.first_name;
                    X1.last_name = updateprofile.last_name;
                }
                nic.h(this.currentAccount).u(true);
                rt7.f(this.currentAccount).k(rt7.l0, new Object[0]);
                rt7.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateprofile, new ng2((byte) 0));
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.s8));
        hashSet.add(Integer.valueOf(lvb.d6));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        hvb hvbVar = this.d;
        jwb.l(this.actionBar, 3, lvb.f8, hvbVar);
        jwb.l(this.actionBar, 1, lvb.v8, hvbVar);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(ag6.M0(2131751221, null));
        this.actionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 18));
        this.c = this.actionBar.w().h(1, 2131231248, pl.M(56.0f), ag6.M0(2131751311, null));
        TLRPC.User X1 = kh7.s1(this.currentAccount).X1(Long.valueOf(nic.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = nic.h(this.currentAccount).f();
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ((LinearLayout) this.fragmentView).setOrientation(1);
        this.fragmentView.setOnTouchListener(new q8((byte) 22));
        if1 if1Var = new if1(this, context, (byte) 0);
        this.a = if1Var;
        if1Var.setTextSize(1, 18.0f);
        if1 if1Var2 = this.a;
        int i3 = lvb.H6;
        jwb.D(if1Var2, i3, hvbVar);
        if1 if1Var3 = this.a;
        int i4 = lvb.G6;
        jwb.X(if1Var3, i4, hvbVar);
        this.a.setBackgroundDrawable(null);
        if1 if1Var4 = this.a;
        int i5 = lvb.k6;
        int i6 = lvb.l6;
        int i7 = lvb.p7;
        jwb.F(if1Var4, i5, i6, i7, hvbVar);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setSingleLine(true);
        if1 if1Var5 = this.a;
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        if1Var5.setGravity(i);
        this.a.setInputType(49152);
        this.a.setImeOptions(5);
        this.a.setHint(ag6.M0(2131750646, null));
        jwb.v(this.a, i4, hvbVar);
        this.a.setCursorSize(pl.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout.addView(this.a, j0f.k(24.0f, 24.0f, 24.0f, 0.0f, -1, 36));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final jf1 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i8, KeyEvent keyEvent) {
                byte b = r2;
                jf1 jf1Var = this.b;
                switch (b) {
                    case 0:
                        if (i8 != 5) {
                            return false;
                        }
                        jf1Var.b.requestFocus();
                        if1 if1Var6 = jf1Var.b;
                        if1Var6.setSelection(if1Var6.length());
                        return true;
                    default:
                        if (i8 != 6) {
                            return false;
                        }
                        jf1Var.c.performClick();
                        return true;
                }
            }
        });
        if1 if1Var6 = new if1(this, context, (byte) 1);
        this.b = if1Var6;
        if1Var6.setTextSize(1, 18.0f);
        jwb.D(this.b, i3, hvbVar);
        jwb.X(this.b, i4, hvbVar);
        this.b.setBackgroundDrawable(null);
        jwb.F(this.b, i5, i6, i7, hvbVar);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setSingleLine(true);
        if1 if1Var7 = this.b;
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        if1Var7.setGravity(i2);
        this.b.setInputType(49152);
        this.b.setImeOptions(6);
        this.b.setHint(ag6.M0(2131748775, null));
        jwb.v(this.b, i4, hvbVar);
        this.b.setCursorSize(pl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        linearLayout.addView(this.b, j0f.k(24.0f, 16.0f, 24.0f, 0.0f, -1, 36));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final jf1 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i8, KeyEvent keyEvent) {
                byte b = r2;
                jf1 jf1Var = this.b;
                switch (b) {
                    case 0:
                        if (i8 != 5) {
                            return false;
                        }
                        jf1Var.b.requestFocus();
                        if1 if1Var62 = jf1Var.b;
                        if1Var62.setSelection(if1Var62.length());
                        return true;
                    default:
                        if (i8 != 6) {
                            return false;
                        }
                        jf1Var.c.performClick();
                        return true;
                }
            }
        });
        if (X1 != null) {
            this.a.setText(X1.first_name);
            if1 if1Var8 = this.a;
            if1Var8.setSelection(if1Var8.length());
            this.b.setText(X1.last_name);
        }
        return this.fragmentView;
    }

    @Override
    public final hvb getResourceProvider() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        if1 if1Var = this.a;
        int i = lvb.k6;
        arrayList.add(new lwb(if1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        if1 if1Var2 = this.a;
        int i2 = lvb.l6;
        arrayList.add(new lwb(if1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.b, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.b, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        return arrayList;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!kh7.e1().getBoolean("view_animations", true)) {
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
