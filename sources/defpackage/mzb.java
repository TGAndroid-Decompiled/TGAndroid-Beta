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
public final class mzb extends e implements zu7 {
    public String E;
    public rqb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final mwb J;
    public final lwb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public t7 c;
    public wtb d;
    public wtb e;
    public gzb f;
    public evb h;
    public wtb n;
    public de r;
    public zk5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public mzb(mwb mwbVar, lwb lwbVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.J = mwbVar;
        this.K = lwbVar;
        if (lwbVar != null) {
            tL_theme = lwbVar.r;
        } else {
            tL_theme = mwbVar.G;
        }
        this.L = tL_theme;
        if (lwbVar != null) {
            i = lwbVar.t;
        } else {
            i = mwbVar.F;
        }
        this.currentAccount = i;
        this.I = z;
    }

    public final boolean Z(String str, boolean z) {
        rqb rqbVar = this.F;
        if (rqbVar != null) {
            bm.r(rqbVar);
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
                            dk.r0(this, kh6.M0(2131743776, null), kh6.M0(2131745166, null), null);
                            return false;
                        }
                        f0(nwb.p7, kh6.M0(2131745166, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            dk.r0(this, kh6.M0(2131743776, null), kh6.M0(2131745169, null), null);
                            return false;
                        }
                        f0(nwb.p7, kh6.M0(2131745169, null));
                        return false;
                    }
                }
            } else {
                f0(nwb.p7, kh6.M0(2131745169, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    dk.r0(this, kh6.M0(2131743776, null), kh6.M0(2131745168, null), null);
                    return false;
                }
                f0(nwb.p7, kh6.M0(2131745168, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.L;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    f0(nwb.w6, kh6.a0("SetUrlAvailable", null, 2131745172, str));
                    return true;
                }
                f0(nwb.F6, kh6.M0(2131745171, null));
                this.E = str;
                rqb rqbVar2 = new rqb(this, str, (byte) 6);
                this.F = rqbVar2;
                bm.g3(rqbVar2, 300L);
            }
            return true;
        } else if (z) {
            dk.r0(this, kh6.M0(2131743776, null), kh6.M0(2131745167, null), null);
            return false;
        } else {
            f0(nwb.p7, kh6.M0(2131745167, null));
            return false;
        }
    }

    public final void a0(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new u0b(this, str, (byte) 14), 2);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.jd));
        hashSet.add(Integer.valueOf(nwb.Db));
        hashSet.add(Integer.valueOf(nwb.Cb));
        hashSet.add(Integer.valueOf(nwb.Bb));
        hashSet.add(Integer.valueOf(nwb.Ab));
        hashSet.add(Integer.valueOf(nwb.tb));
        hashSet.add(Integer.valueOf(nwb.sb));
        hashSet.add(Integer.valueOf(nwb.wb));
        hashSet.add(Integer.valueOf(nwb.vb));
        hashSet.add(Integer.valueOf(nwb.ub));
        hashSet.add(Integer.valueOf(nwb.rb));
        hashSet.add(Integer.valueOf(nwb.ta));
        hashSet.add(Integer.valueOf(nwb.Uc));
        hashSet.add(Integer.valueOf(nwb.ra));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.w6));
        hashSet.add(Integer.valueOf(nwb.F6));
        hashSet.add(Integer.valueOf(nwb.p7));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    public final void b0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            mf4.g(e, true);
        }
        nwb.I1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void c0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            mf4.g(e, true);
        }
        dk.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(kh6.M0(2131747987, null));
        } else {
            aVar.setTitle(kh6.M0(2131751176, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 19));
        this.c = this.actionBar.x().e(1, kh6.M0(2131751312, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        lxb.h(nwb.a7, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new m12((byte) 29));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = nwb.d6;
        lxb.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, k1f.o(-1, -2));
        zk5 zk5Var = new zk5(context, 23);
        this.s = zk5Var;
        zk5Var.setText(kh6.M0(2131748935, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = nwb.H6;
        lxb.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = nwb.G6;
        lxb.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (kh6.a0) {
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
        this.b.setHint(kh6.M0(2131743762, null));
        lxb.v(this.b, i4, null);
        this.b.setCursorSize(bm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, k1f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final mzb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                mzb mzbVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        bm.w1(mzbVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = mzbVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new bcc(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, k1f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().P2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        lxb.D(this.w, i3, null);
        lxb.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, k1f.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        lxb.D(this.a, i3, null);
        lxb.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(kh6.M0(2131745165, null));
        lxb.v(this.a, i4, null);
        this.a.setCursorSize(bm.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, k1f.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final mzb b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                mzb mzbVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        bm.w1(mzbVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = mzbVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new sl6(this, (byte) 20));
        if (z) {
            this.a.setOnFocusChangeListener(new cu0(this, (byte) 19));
        }
        wtb wtbVar = new wtb(context);
        this.e = wtbVar;
        int i5 = nwb.b7;
        lxb.Z(wtbVar, context, 2131231236, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, k1f.o(-1, -2));
        wtb wtbVar2 = new wtb(context);
        this.d = wtbVar2;
        wtbVar2.getTextView().setMovementMethod(new xl((byte) 3));
        lxb.C(this.d.getTextView(), nwb.K6, null);
        wtb wtbVar3 = this.d;
        if (z) {
            wtbVar3.setText(bm.V2(kh6.M0(2131743771, null)));
        } else {
            SpannableStringBuilder V2 = bm.V2(kh6.M0(2131743730, null));
            this.H = V2;
            wtbVar3.setText(V2);
        }
        linearLayout2.addView(this.d, k1f.o(-1, -2));
        wtb wtbVar4 = this.d;
        if (z) {
            lxb.Z(wtbVar4, context, 2131231235, i5);
            gzb gzbVar = new gzb(context, this.parentLayout, 1);
            this.f = gzbVar;
            linearLayout2.addView(gzbVar, k1f.o(-1, -2));
            evb evbVar = new evb(context);
            this.h = evbVar;
            pg0 M0 = nwb.M0(true);
            hxb M = lxb.M(i2);
            hxb M2 = lxb.M(nwb.i6);
            evbVar.setBackground(M0);
            lxb.j(evbVar, M0, M, M2, null);
            this.h.b(kh6.M0(2131743387, null), false);
            linearLayout2.addView(this.h, k1f.o(-1, -2));
            this.h.setOnClickListener(new ahb(this, context, (byte) 6));
            wtb wtbVar5 = new wtb(context);
            this.n = wtbVar5;
            wtbVar5.setText(bm.V2(kh6.M0(2131743386, null)));
            lxb.Z(this.n, context, 2131231236, i5);
            linearLayout2.addView(this.n, k1f.o(-1, -2));
        } else {
            lxb.Z(wtbVar4, context, 2131231236, i5);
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
        int i3 = dv7.N2;
        lwb lwbVar = this.K;
        mwb mwbVar = this.J;
        if (i == i3) {
            mwb mwbVar2 = (mwb) objArr[0];
            lwb lwbVar2 = (lwb) objArr[1];
            if (mwbVar2 == mwbVar && lwbVar2 == lwbVar && (deVar2 = this.r) != null) {
                try {
                    deVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                nwb.t(mwbVar, true, false);
                finishFragment();
            }
        } else if (i == dv7.O2) {
            mwb mwbVar3 = (mwb) objArr[0];
            lwb lwbVar3 = (lwb) objArr[1];
            if (mwbVar3 == mwbVar && lwbVar3 == lwbVar && (deVar = this.r) != null) {
                try {
                    deVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
            }
        }
    }

    public final void e0() {
        if (!Z(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            dk.r0(this, kh6.M0(2131743776, null), kh6.M0(2131743763, null), null);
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
            mwb mwbVar = this.J;
            mwbVar.a = obj;
            mwbVar.G.slug = this.a.getText().toString();
            nwb.x1(mwbVar, true, true, true);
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
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new u0b(this, updatetheme, (byte) 15), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new pu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void f0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        wtb wtbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            wtbVar.setVisibility(8);
            wtb wtbVar2 = this.d;
            if (z) {
                lxb.Z(wtbVar2, getParentActivity(), 2131231235, nwb.b7);
                return;
            } else {
                lxb.Z(wtbVar2, getParentActivity(), 2131231236, nwb.b7);
                return;
            }
        }
        wtbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        wtb wtbVar3 = this.d;
        if (z) {
            lxb.Z(wtbVar3, getParentActivity(), 2131231237, nwb.b7);
        } else {
            wtbVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.k6));
        arrayList.add(new nxb(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l6));
        arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Vc));
        arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Wc));
        arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ld));
        arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Rb));
        arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Nd));
        arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Tb));
        arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Pd));
        arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ub));
        arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Rd));
        arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Wb));
        arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ee));
        arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.jc));
        arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.fe));
        arrayList.add(new nxb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ec));
        return arrayList;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, dv7.N2);
        getNotificationCenter().b(this, dv7.O2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, dv7.N2);
        getNotificationCenter().n(this, dv7.O2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!xi7.e1().getBoolean("view_animations", true) && this.I) {
            this.a.requestFocus();
            bm.H3(this.a);
        }
        bm.Y2(getParentActivity(), this.classGuid);
        bm.B2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                lxb.l(editTextBoldCursor, 30, nwb.G6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                lxb.l(editTextBoldCursor2, 30, nwb.G6, null);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !this.I) {
            this.a.requestFocus();
            bm.H3(this.a);
        }
    }
}
