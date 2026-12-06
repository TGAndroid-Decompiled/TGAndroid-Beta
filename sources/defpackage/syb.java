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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class syb extends e implements ut7 {
    public String E;
    public geb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final rvb J;
    public final qvb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public t7 c;
    public atb d;
    public atb e;
    public myb f;
    public iub h;
    public atb n;
    public wd r;
    public vj5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public syb(rvb rvbVar, qvb qvbVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.J = rvbVar;
        this.K = qvbVar;
        if (qvbVar != null) {
            tL_theme = qvbVar.r;
        } else {
            tL_theme = rvbVar.G;
        }
        this.L = tL_theme;
        if (qvbVar != null) {
            i = qvbVar.t;
        } else {
            i = rvbVar.F;
        }
        this.currentAccount = i;
        this.I = z;
    }

    public final boolean Z(String str, boolean z) {
        geb gebVar = this.F;
        if (gebVar != null) {
            ul.r(gebVar);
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
                            xj.r0(this, fg6.M0(2131743785, null), fg6.M0(2131745175, null), null);
                            return false;
                        }
                        f0(svb.p7, fg6.M0(2131745175, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            xj.r0(this, fg6.M0(2131743785, null), fg6.M0(2131745178, null), null);
                            return false;
                        }
                        f0(svb.p7, fg6.M0(2131745178, null));
                        return false;
                    }
                }
            } else {
                f0(svb.p7, fg6.M0(2131745178, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    xj.r0(this, fg6.M0(2131743785, null), fg6.M0(2131745177, null), null);
                    return false;
                }
                f0(svb.p7, fg6.M0(2131745177, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.L;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    f0(svb.w6, fg6.a0("SetUrlAvailable", null, 2131745181, str));
                    return true;
                }
                f0(svb.F6, fg6.M0(2131745180, null));
                this.E = str;
                geb gebVar2 = new geb(this, str, (byte) 26);
                this.F = gebVar2;
                ul.f3(gebVar2, 300L);
            }
            return true;
        } else if (z) {
            xj.r0(this, fg6.M0(2131743785, null), fg6.M0(2131745176, null), null);
            return false;
        } else {
            f0(svb.p7, fg6.M0(2131745176, null));
            return false;
        }
    }

    public final void a0(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new xza(this, str, (byte) 14), 2);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.jd));
        hashSet.add(Integer.valueOf(svb.Db));
        hashSet.add(Integer.valueOf(svb.Cb));
        hashSet.add(Integer.valueOf(svb.Bb));
        hashSet.add(Integer.valueOf(svb.Ab));
        hashSet.add(Integer.valueOf(svb.tb));
        hashSet.add(Integer.valueOf(svb.sb));
        hashSet.add(Integer.valueOf(svb.wb));
        hashSet.add(Integer.valueOf(svb.vb));
        hashSet.add(Integer.valueOf(svb.ub));
        hashSet.add(Integer.valueOf(svb.rb));
        hashSet.add(Integer.valueOf(svb.ta));
        hashSet.add(Integer.valueOf(svb.Uc));
        hashSet.add(Integer.valueOf(svb.ra));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.w6));
        hashSet.add(Integer.valueOf(svb.F6));
        hashSet.add(Integer.valueOf(svb.p7));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    public final void b0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            if4.g(e, true);
        }
        svb.I1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void c0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            if4.g(e, true);
        }
        xj.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(fg6.M0(2131747996, null));
        } else {
            aVar.setTitle(fg6.M0(2131751176, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 19));
        this.c = this.actionBar.x().e(1, fg6.M0(2131751312, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        qwb.h(svb.a7, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new i12((byte) 29));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = svb.d6;
        qwb.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, n0f.o(-1, -2));
        vj5 vj5Var = new vj5(context, 23);
        this.s = vj5Var;
        vj5Var.setText(fg6.M0(2131748944, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = svb.H6;
        qwb.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = svb.G6;
        qwb.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (fg6.a0) {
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
        this.b.setHint(fg6.M0(2131743771, null));
        qwb.v(this.b, i4, null);
        this.b.setCursorSize(ul.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, n0f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final syb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                syb sybVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        ul.v1(sybVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = sybVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new hbc(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, n0f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().P2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        qwb.D(this.w, i3, null);
        qwb.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, n0f.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        qwb.D(this.a, i3, null);
        qwb.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(fg6.M0(2131745174, null));
        qwb.v(this.a, i4, null);
        this.a.setCursorSize(ul.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, n0f.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final syb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                syb sybVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        ul.v1(sybVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = sybVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new fm6(this, (byte) 18));
        if (z) {
            this.a.setOnFocusChangeListener(new xt0(this, (byte) 19));
        }
        atb atbVar = new atb(context);
        this.e = atbVar;
        int i5 = svb.b7;
        qwb.Z(atbVar, context, 2131231236, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, n0f.o(-1, -2));
        atb atbVar2 = new atb(context);
        this.d = atbVar2;
        atbVar2.getTextView().setMovementMethod(new ql((byte) 3));
        qwb.C(this.d.getTextView(), svb.K6, null);
        atb atbVar3 = this.d;
        if (z) {
            atbVar3.setText(ul.U2(fg6.M0(2131743780, null)));
        } else {
            SpannableStringBuilder U2 = ul.U2(fg6.M0(2131743739, null));
            this.H = U2;
            atbVar3.setText(U2);
        }
        linearLayout2.addView(this.d, n0f.o(-1, -2));
        atb atbVar4 = this.d;
        if (z) {
            qwb.Z(atbVar4, context, 2131231235, i5);
            myb mybVar = new myb(context, this.parentLayout, 1);
            this.f = mybVar;
            linearLayout2.addView(mybVar, n0f.o(-1, -2));
            iub iubVar = new iub(context);
            this.h = iubVar;
            kg0 M0 = svb.M0(true);
            mwb M = qwb.M(i2);
            mwb M2 = qwb.M(svb.i6);
            iubVar.setBackground(M0);
            qwb.j(iubVar, M0, M, M2, null);
            this.h.b(fg6.M0(2131743396, null), false);
            linearLayout2.addView(this.h, n0f.o(-1, -2));
            this.h.setOnClickListener(new vpb(this, context, (byte) 4));
            atb atbVar5 = new atb(context);
            this.n = atbVar5;
            atbVar5.setText(ul.U2(fg6.M0(2131743395, null)));
            qwb.Z(this.n, context, 2131231236, i5);
            linearLayout2.addView(this.n, n0f.o(-1, -2));
        } else {
            qwb.Z(atbVar4, context, 2131231236, i5);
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
        wd wdVar;
        wd wdVar2;
        int i3 = yt7.N2;
        qvb qvbVar = this.K;
        rvb rvbVar = this.J;
        if (i == i3) {
            rvb rvbVar2 = (rvb) objArr[0];
            qvb qvbVar2 = (qvb) objArr[1];
            if (rvbVar2 == rvbVar && qvbVar2 == qvbVar && (wdVar2 = this.r) != null) {
                try {
                    wdVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    if4.g(e, true);
                }
                svb.t(rvbVar, true, false);
                finishFragment();
            }
        } else if (i == yt7.O2) {
            rvb rvbVar3 = (rvb) objArr[0];
            qvb qvbVar3 = (qvb) objArr[1];
            if (rvbVar3 == rvbVar && qvbVar3 == qvbVar && (wdVar = this.r) != null) {
                try {
                    wdVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
            }
        }
    }

    public final void e0() {
        if (!Z(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            xj.r0(this, fg6.M0(2131743785, null), fg6.M0(2131743772, null), null);
            return;
        }
        boolean z = this.I;
        TLRPC.TL_theme tL_theme = this.L;
        if (z) {
            String str = tL_theme.title;
            wd wdVar = new wd(3, null, getParentActivity());
            this.r = wdVar;
            wdVar.setOnCancelListener(new Object());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            rvb rvbVar = this.J;
            rvbVar.a = obj;
            rvbVar.G.slug = this.a.getText().toString();
            svb.x1(rvbVar, true, true, true);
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
        this.r = new wd(3, null, getParentActivity());
        TL_account.updateTheme updatetheme = new TL_account.updateTheme();
        TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
        tL_inputTheme.id = tL_theme.id;
        tL_inputTheme.access_hash = tL_theme.access_hash;
        updatetheme.theme = tL_inputTheme;
        updatetheme.format = "android";
        updatetheme.slug = obj2;
        int i = updatetheme.flags;
        updatetheme.title = obj3;
        updatetheme.flags = i | 3;
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new xza(this, updatetheme, (byte) 15), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new ku0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void f0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        atb atbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            atbVar.setVisibility(8);
            atb atbVar2 = this.d;
            if (z) {
                qwb.Z(atbVar2, getParentActivity(), 2131231235, svb.b7);
                return;
            } else {
                qwb.Z(atbVar2, getParentActivity(), 2131231236, svb.b7);
                return;
            }
        }
        atbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        atb atbVar3 = this.d;
        if (z) {
            qwb.Z(atbVar3, getParentActivity(), 2131231237, svb.b7);
        } else {
            atbVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.k6));
        arrayList.add(new swb(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l6));
        arrayList.add(new swb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Vc));
        arrayList.add(new swb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Wc));
        arrayList.add(new swb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ld));
        arrayList.add(new swb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Rb));
        arrayList.add(new swb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Nd));
        arrayList.add(new swb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Tb));
        arrayList.add(new swb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Pd));
        arrayList.add(new swb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ub));
        arrayList.add(new swb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Rd));
        arrayList.add(new swb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Wb));
        arrayList.add(new swb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.ee));
        arrayList.add(new swb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.jc));
        arrayList.add(new swb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.fe));
        arrayList.add(new swb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.ec));
        return arrayList;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yt7.N2);
        getNotificationCenter().b(this, yt7.O2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yt7.N2);
        getNotificationCenter().n(this, yt7.O2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!qh7.e1().getBoolean("view_animations", true) && this.I) {
            this.a.requestFocus();
            ul.G3(this.a);
        }
        ul.X2(getParentActivity(), this.classGuid);
        ul.A2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                qwb.l(editTextBoldCursor, 30, svb.G6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                qwb.l(editTextBoldCursor2, 30, svb.G6, null);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !this.I) {
            this.a.requestFocus();
            ul.G3(this.a);
        }
    }
}
