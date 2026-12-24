package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_createTheme;
import org.telegram.tlgen.TLMethod_account_updateTheme;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class t3c extends e implements tw7 {
    public String E;
    public ijb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final o0c J;
    public final n0c K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public t7 c;
    public wxb d;
    public wxb e;
    public p3c f;
    public fzb h;
    public wxb n;
    public de r;
    public jm5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public t3c(o0c o0cVar, n0c n0cVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.J = o0cVar;
        this.K = n0cVar;
        if (n0cVar != null) {
            tL_theme = n0cVar.r;
        } else {
            tL_theme = o0cVar.G;
        }
        this.L = tL_theme;
        if (n0cVar != null) {
            i = n0cVar.t;
        } else {
            i = o0cVar.F;
        }
        this.currentAccount = i;
        this.I = z;
    }

    public final boolean Z(String str, boolean z) {
        ijb ijbVar = this.F;
        if (ijbVar != null) {
            bm.r(ijbVar);
            this.F = null;
            this.E = null;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            }
        }
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (i == 0 && charAt >= '0' && charAt <= '9') {
                        if (z) {
                            dk.r0(this, wi6.M0(2131743667, null), wi6.M0(2131745086, null), null);
                            return false;
                        }
                        f0(p0c.j7, wi6.M0(2131745086, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            dk.r0(this, wi6.M0(2131743667, null), wi6.M0(2131745089, null), null);
                            return false;
                        }
                        f0(p0c.j7, wi6.M0(2131745089, null));
                        return false;
                    }
                }
            } else {
                f0(p0c.j7, wi6.M0(2131745089, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    dk.r0(this, wi6.M0(2131743667, null), wi6.M0(2131745088, null), null);
                    return false;
                }
                f0(p0c.j7, wi6.M0(2131745088, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.L;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    f0(p0c.q6, wi6.a0("SetUrlAvailable", null, 2131745092, str));
                    return true;
                }
                f0(p0c.z6, wi6.M0(2131745091, null));
                this.E = str;
                ijb ijbVar2 = new ijb(this, str, (byte) 18);
                this.F = ijbVar2;
                bm.h3(ijbVar2, 300L);
            }
            return true;
        } else if (z) {
            dk.r0(this, wi6.M0(2131743667, null), wi6.M0(2131745087, null), null);
            return false;
        } else {
            f0(p0c.j7, wi6.M0(2131745087, null));
            return false;
        }
    }

    public final void a0(String str) {
        TLMethod_account_createTheme tLMethod_account_createTheme = new TLMethod_account_createTheme();
        tLMethod_account_createTheme.slug = str;
        tLMethod_account_createTheme.title = "";
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_createTheme, new nwa(this, str, (byte) 18), 2);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.dd));
        hashSet.add(Integer.valueOf(p0c.xb));
        hashSet.add(Integer.valueOf(p0c.wb));
        hashSet.add(Integer.valueOf(p0c.vb));
        hashSet.add(Integer.valueOf(p0c.ub));
        hashSet.add(Integer.valueOf(p0c.nb));
        hashSet.add(Integer.valueOf(p0c.mb));
        hashSet.add(Integer.valueOf(p0c.qb));
        hashSet.add(Integer.valueOf(p0c.pb));
        hashSet.add(Integer.valueOf(p0c.ob));
        hashSet.add(Integer.valueOf(p0c.lb));
        hashSet.add(Integer.valueOf(p0c.na));
        hashSet.add(Integer.valueOf(p0c.Oc));
        hashSet.add(Integer.valueOf(p0c.la));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.q6));
        hashSet.add(Integer.valueOf(p0c.z6));
        hashSet.add(Integer.valueOf(p0c.j7));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    public final void b0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            zf4.g(e, true);
        }
        p0c.H1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void c0(TLRPC.TL_error tL_error, TLMethod_account_updateTheme tLMethod_account_updateTheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            zf4.g(e, true);
        }
        dk.c0(this.currentAccount, tL_error, this, tLMethod_account_updateTheme, new Object[0]);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(wi6.M0(2131747914, null));
        } else {
            aVar.setTitle(wi6.M0(2131751174, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 20));
        this.c = this.actionBar.w().d(1, wi6.M0(2131751310, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        r1c.h(p0c.U6, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new s52((byte) 25));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = p0c.X5;
        r1c.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, o6f.o(-1, -2));
        jm5 jm5Var = new jm5(context, 23);
        this.s = jm5Var;
        jm5Var.setText(wi6.M0(2131748869, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = p0c.B6;
        r1c.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = p0c.A6;
        r1c.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor4.setGravity(i | 16);
        this.b.setBackgroundDrawable(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(wi6.M0(2131743653, null));
        r1c.v(this.b, i4, null);
        this.b.setCursorSize(bm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, o6f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final t3c b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                t3c t3cVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        bm.x1(t3cVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = t3cVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new ogc(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, o6f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().P2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        r1c.D(this.w, i3, null);
        r1c.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, o6f.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        r1c.D(this.a, i3, null);
        r1c.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(wi6.M0(2131745085, null));
        r1c.v(this.a, i4, null);
        this.a.setCursorSize(bm.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, o6f.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final t3c b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                t3c t3cVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        bm.x1(t3cVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = t3cVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new fn6(this, (byte) 20));
        if (z) {
            this.a.setOnFocusChangeListener(new yt0(this, (byte) 19));
        }
        wxb wxbVar = new wxb(context);
        this.e = wxbVar;
        int i5 = p0c.V6;
        r1c.Z(wxbVar, context, 2131231238, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, o6f.o(-1, -2));
        wxb wxbVar2 = new wxb(context);
        this.d = wxbVar2;
        wxbVar2.getTextView().setMovementMethod(new xl((byte) 3));
        r1c.C(this.d.getTextView(), p0c.E6, null);
        wxb wxbVar3 = this.d;
        if (z) {
            wxbVar3.setText(bm.W2(wi6.M0(2131743662, null)));
        } else {
            SpannableStringBuilder W2 = bm.W2(wi6.M0(2131743621, null));
            this.H = W2;
            wxbVar3.setText(W2);
        }
        linearLayout2.addView(this.d, o6f.o(-1, -2));
        wxb wxbVar4 = this.d;
        if (z) {
            r1c.Z(wxbVar4, context, 2131231237, i5);
            p3c p3cVar = new p3c(context, this.parentLayout, 1);
            this.f = p3cVar;
            linearLayout2.addView(p3cVar, o6f.o(-1, -2));
            fzb fzbVar = new fzb(context);
            this.h = fzbVar;
            tx9 L0 = p0c.L0(true);
            n1c M = r1c.M(i2);
            n1c M2 = r1c.M(p0c.c6);
            fzbVar.setBackground(L0);
            r1c.j(fzbVar, L0, M, M2, null);
            this.h.b(wi6.M0(2131743276, null), false);
            linearLayout2.addView(this.h, o6f.o(-1, -2));
            this.h.setOnClickListener(new sub(this, context, (byte) 4));
            wxb wxbVar5 = new wxb(context);
            this.n = wxbVar5;
            wxbVar5.setText(bm.W2(wi6.M0(2131743275, null)));
            r1c.Z(this.n, context, 2131231238, i5);
            linearLayout2.addView(this.n, o6f.o(-1, -2));
        } else {
            r1c.Z(wxbVar4, context, 2131231238, i5);
        }
        TLRPC.TL_theme tL_theme = this.L;
        if (tL_theme != null) {
            this.G = true;
            this.b.setText(tL_theme.title);
            EditTextBoldCursor editTextBoldCursor7 = this.b;
            editTextBoldCursor7.setSelection(editTextBoldCursor7.length());
            this.a.setText(tL_theme.slug);
            EditTextBoldCursor editTextBoldCursor8 = this.a;
            editTextBoldCursor8.setSelection(editTextBoldCursor8.length());
            this.G = false;
        }
        return this.fragmentView;
    }

    public final void d0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        de deVar;
        de deVar2;
        int i3 = xw7.N2;
        n0c n0cVar = this.K;
        o0c o0cVar = this.J;
        if (i == i3) {
            o0c o0cVar2 = (o0c) objArr[0];
            n0c n0cVar2 = (n0c) objArr[1];
            if (o0cVar2 == o0cVar && n0cVar2 == n0cVar && (deVar2 = this.r) != null) {
                try {
                    deVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                p0c.q(o0cVar, true, false);
                finishFragment();
            }
        } else if (i == xw7.O2) {
            o0c o0cVar3 = (o0c) objArr[0];
            n0c n0cVar3 = (n0c) objArr[1];
            if (o0cVar3 == o0cVar && n0cVar3 == n0cVar && (deVar = this.r) != null) {
                try {
                    deVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
            }
        }
    }

    public final void e0() {
        if (!Z(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            dk.r0(this, wi6.M0(2131743667, null), wi6.M0(2131743654, null), null);
            return;
        }
        boolean z = this.I;
        TLRPC.TL_theme tL_theme = this.L;
        if (z) {
            String str = tL_theme.title;
            de deVar = new de(3, null, getParentActivity());
            this.r = deVar;
            deVar.setOnCancelListener(new Object());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            o0c o0cVar = this.J;
            o0cVar.a = obj;
            o0cVar.G.slug = this.a.getText().toString();
            p0c.v1(o0cVar, true, true, true);
            return;
        }
        String str2 = tL_theme.slug;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = tL_theme.title;
        if (str4 != null) {
            str3 = str4;
        }
        String obj2 = this.a.getText().toString();
        String obj3 = this.b.getText().toString();
        if (str2.equals(obj2) && str3.equals(obj3)) {
            finishFragment();
            return;
        }
        this.r = new de(3, null, getParentActivity());
        TLMethod_account_updateTheme tLMethod_account_updateTheme = new TLMethod_account_updateTheme();
        TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
        tL_inputTheme.id = tL_theme.id;
        tL_inputTheme.access_hash = tL_theme.access_hash;
        tLMethod_account_updateTheme.theme = tL_inputTheme;
        tLMethod_account_updateTheme.format = "android";
        tLMethod_account_updateTheme.slug = obj2;
        tLMethod_account_updateTheme.title = obj3;
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_updateTheme, new nwa(this, tLMethod_account_updateTheme, (byte) 19), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new lu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void f0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        wxb wxbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            wxbVar.setVisibility(8);
            wxb wxbVar2 = this.d;
            if (z) {
                r1c.Z(wxbVar2, getParentActivity(), 2131231237, p0c.V6);
                return;
            } else {
                r1c.Z(wxbVar2, getParentActivity(), 2131231238, p0c.V6);
                return;
            }
        }
        wxbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        wxb wxbVar3 = this.d;
        if (z) {
            r1c.Z(wxbVar3, getParentActivity(), 2131231239, p0c.V6);
        } else {
            wxbVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.e6));
        arrayList.add(new t1c(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f6));
        arrayList.add(new t1c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Pc));
        arrayList.add(new t1c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Qc));
        arrayList.add(new t1c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Fd));
        arrayList.add(new t1c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Lb));
        arrayList.add(new t1c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Hd));
        arrayList.add(new t1c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Nb));
        arrayList.add(new t1c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Jd));
        arrayList.add(new t1c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ob));
        arrayList.add(new t1c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ld));
        arrayList.add(new t1c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Qb));
        arrayList.add(new t1c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Yd));
        arrayList.add(new t1c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.dc));
        arrayList.add(new t1c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Zd));
        arrayList.add(new t1c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Yb));
        return arrayList;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, xw7.N2);
        getNotificationCenter().b(this, xw7.O2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, xw7.N2);
        getNotificationCenter().n(this, xw7.O2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!pk7.e1().getBoolean("view_animations", true) && this.I) {
            this.a.requestFocus();
            bm.I3(this.a);
        }
        bm.Z2(getParentActivity(), this.classGuid);
        bm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                r1c.l(editTextBoldCursor, 30, p0c.A6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                r1c.l(editTextBoldCursor2, 30, p0c.A6, null);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !this.I) {
            this.a.requestFocus();
            bm.I3(this.a);
        }
    }
}
