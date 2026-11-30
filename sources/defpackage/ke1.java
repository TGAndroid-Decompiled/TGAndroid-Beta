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
public final class ke1 extends e {
    public je1 a;
    public je1 b;
    public r7 c;
    public kqb d;

    public final void X() {
        String str;
        TLRPC.User f = pdc.h(this.currentAccount).f();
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
                TLRPC.User X1 = ce7.s1(this.currentAccount).X1(Long.valueOf(pdc.h(this.currentAccount).e()));
                if (X1 != null) {
                    X1.first_name = updateprofile.first_name;
                    X1.last_name = updateprofile.last_name;
                }
                pdc.h(this.currentAccount).u(true);
                ep7.f(this.currentAccount).k(ep7.j0, new Object[0]);
                ep7.f(this.currentAccount).k(2, 1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateprofile, new gf2((byte) 0));
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        kqb kqbVar = this.d;
        nrb.l(this.actionBar, 3, pqb.f8, kqbVar);
        nrb.l(this.actionBar, 1, pqb.v8, kqbVar);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(sc6.M0(2131751221, null));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 18));
        this.c = this.actionBar.u().h(1, 2131231248, gl.M(56.0f), sc6.M0(2131751311, null));
        TLRPC.User X1 = ce7.s1(this.currentAccount).X1(Long.valueOf(pdc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = pdc.h(this.currentAccount).f();
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ((LinearLayout) this.fragmentView).setOrientation(1);
        this.fragmentView.setOnTouchListener(new p8((byte) 22));
        je1 je1Var = new je1(this, context, (byte) 0);
        this.a = je1Var;
        je1Var.setTextSize(1, 18.0f);
        je1 je1Var2 = this.a;
        int i3 = pqb.H6;
        nrb.D(je1Var2, i3, kqbVar);
        je1 je1Var3 = this.a;
        int i4 = pqb.G6;
        nrb.X(je1Var3, i4, kqbVar);
        this.a.setBackgroundDrawable(null);
        je1 je1Var4 = this.a;
        int i5 = pqb.k6;
        int i6 = pqb.l6;
        int i7 = pqb.p7;
        nrb.F(je1Var4, i5, i6, i7, kqbVar);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setSingleLine(true);
        je1 je1Var5 = this.a;
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        je1Var5.setGravity(i);
        this.a.setInputType(49152);
        this.a.setImeOptions(5);
        this.a.setHint(sc6.M0(2131750646, null));
        nrb.v(this.a, i4, kqbVar);
        this.a.setCursorSize(gl.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout.addView(this.a, que.k(24.0f, 24.0f, 24.0f, 0.0f, -1, 36));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final ke1 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i8, KeyEvent keyEvent) {
                byte b = r2;
                ke1 ke1Var = this.b;
                switch (b) {
                    case 0:
                        if (i8 != 5) {
                            return false;
                        }
                        ke1Var.b.requestFocus();
                        je1 je1Var6 = ke1Var.b;
                        je1Var6.setSelection(je1Var6.length());
                        return true;
                    default:
                        if (i8 != 6) {
                            return false;
                        }
                        ke1Var.c.performClick();
                        return true;
                }
            }
        });
        je1 je1Var6 = new je1(this, context, (byte) 1);
        this.b = je1Var6;
        je1Var6.setTextSize(1, 18.0f);
        nrb.D(this.b, i3, kqbVar);
        nrb.X(this.b, i4, kqbVar);
        this.b.setBackgroundDrawable(null);
        nrb.F(this.b, i5, i6, i7, kqbVar);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setSingleLine(true);
        je1 je1Var7 = this.b;
        if (sc6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        je1Var7.setGravity(i2);
        this.b.setInputType(49152);
        this.b.setImeOptions(6);
        this.b.setHint(sc6.M0(2131748778, null));
        nrb.v(this.b, i4, kqbVar);
        this.b.setCursorSize(gl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        linearLayout.addView(this.b, que.k(24.0f, 16.0f, 24.0f, 0.0f, -1, 36));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final ke1 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i8, KeyEvent keyEvent) {
                byte b = r2;
                ke1 ke1Var = this.b;
                switch (b) {
                    case 0:
                        if (i8 != 5) {
                            return false;
                        }
                        ke1Var.b.requestFocus();
                        je1 je1Var62 = ke1Var.b;
                        je1Var62.setSelection(je1Var62.length());
                        return true;
                    default:
                        if (i8 != 6) {
                            return false;
                        }
                        ke1Var.c.performClick();
                        return true;
                }
            }
        });
        if (X1 != null) {
            this.a.setText(X1.first_name);
            je1 je1Var8 = this.a;
            je1Var8.setSelection(je1Var8.length());
            this.b.setText(X1.last_name);
        }
        return this.fragmentView;
    }

    @Override
    public final kqb getResourceProvider() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        je1 je1Var = this.a;
        int i = pqb.k6;
        arrayList.add(new prb(je1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        je1 je1Var2 = this.a;
        int i2 = pqb.l6;
        arrayList.add(new prb(je1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.b, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.b, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        return arrayList;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!ce7.e1().getBoolean("view_animations", true)) {
            this.a.requestFocus();
            gl.F3(this.a);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            gl.e3(new fv0(this, (byte) 22), 100L);
        }
    }
}
