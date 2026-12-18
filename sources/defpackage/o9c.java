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
public final class o9c extends e implements r18 {
    public String H;
    public hob I;
    public boolean J;
    public SpannableStringBuilder K;
    public final boolean L;
    public final i6c M;
    public final h6c N;
    public final TLRPC.TL_theme O;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public t7 c;
    public r3c d;
    public r3c e;
    public k9c f;
    public z4c h;
    public r3c n;
    public ee r;
    public qq5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public o9c(i6c i6cVar, h6c h6cVar, boolean z) {
        super(null);
        TLRPC.TL_theme tL_theme;
        int i;
        this.M = i6cVar;
        this.N = h6cVar;
        if (h6cVar != null) {
            tL_theme = h6cVar.r;
        } else {
            tL_theme = i6cVar.J;
        }
        this.O = tL_theme;
        if (h6cVar != null) {
            i = h6cVar.t;
        } else {
            i = i6cVar.I;
        }
        this.currentAccount = i;
        this.L = z;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.dd));
        hashSet.add(Integer.valueOf(j6c.xb));
        hashSet.add(Integer.valueOf(j6c.wb));
        hashSet.add(Integer.valueOf(j6c.vb));
        hashSet.add(Integer.valueOf(j6c.ub));
        hashSet.add(Integer.valueOf(j6c.nb));
        hashSet.add(Integer.valueOf(j6c.mb));
        hashSet.add(Integer.valueOf(j6c.qb));
        hashSet.add(Integer.valueOf(j6c.pb));
        hashSet.add(Integer.valueOf(j6c.ob));
        hashSet.add(Integer.valueOf(j6c.lb));
        hashSet.add(Integer.valueOf(j6c.na));
        hashSet.add(Integer.valueOf(j6c.Oc));
        hashSet.add(Integer.valueOf(j6c.la));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.q6));
        hashSet.add(Integer.valueOf(j6c.z6));
        hashSet.add(Integer.valueOf(j6c.j7));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.L;
        if (z) {
            aVar.setTitle(on6.M0(2131747927, null));
        } else {
            aVar.setTitle(on6.M0(2131751177, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 20));
        this.c = this.actionBar.w().d(1, on6.M0(2131751313, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        m7c.h(j6c.U6, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new a72((byte) 25));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i2 = j6c.X5;
        m7c.h(i2, null, linearLayout4);
        linearLayout2.addView(this.x, zdf.o(-1, -2));
        qq5 qq5Var = new qq5(context, 23);
        this.s = qq5Var;
        qq5Var.setText(on6.M0(2131748882, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i3 = j6c.B6;
        m7c.D(editTextBoldCursor2, i3, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i4 = j6c.A6;
        m7c.X(editTextBoldCursor3, i4, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        EditTextBoldCursor editTextBoldCursor4 = this.b;
        if (on6.a0) {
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
        this.b.setHint(on6.M0(2131743696, null));
        m7c.v(this.b, i4, null);
        this.b.setCursorSize(cm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, zdf.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final o9c b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                o9c o9cVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        cm.w1(o9cVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = o9cVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.x.addView(new pmc(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, zdf.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor5;
        editTextBoldCursor5.setText(getMessagesController().S2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        m7c.D(this.w, i3, null);
        m7c.X(this.w, i4, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, zdf.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor6 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor6;
        editTextBoldCursor6.setTextSize(1, 18.0f);
        m7c.D(this.a, i3, null);
        m7c.X(this.a, i4, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(on6.M0(2131745099, null));
        m7c.v(this.a, i4, null);
        this.a.setCursorSize(cm.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, zdf.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final o9c b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView, int i5, KeyEvent keyEvent) {
                t7 t7Var;
                byte b = r2;
                o9c o9cVar = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 6) {
                            return false;
                        }
                        cm.w1(o9cVar.b);
                        return true;
                    default:
                        if (i5 != 6 || (t7Var = o9cVar.c) == null) {
                            return false;
                        }
                        t7Var.performClick();
                        return true;
                }
            }
        });
        this.a.addTextChangedListener(new xr6(this, (byte) 20));
        if (z) {
            this.a.setOnFocusChangeListener(new qu0(this, (byte) 19));
        }
        r3c r3cVar = new r3c(context);
        this.e = r3cVar;
        int i5 = j6c.V6;
        m7c.Z(r3cVar, context, 2131231238, i5);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, zdf.o(-1, -2));
        r3c r3cVar2 = new r3c(context);
        this.d = r3cVar2;
        r3cVar2.getTextView().setMovementMethod(new yl((byte) 3));
        m7c.C(this.d.getTextView(), j6c.E6, null);
        r3c r3cVar3 = this.d;
        if (z) {
            r3cVar3.setText(cm.V2(on6.M0(2131743705, null)));
        } else {
            SpannableStringBuilder V2 = cm.V2(on6.M0(2131743664, null));
            this.K = V2;
            r3cVar3.setText(V2);
        }
        linearLayout2.addView(this.d, zdf.o(-1, -2));
        r3c r3cVar4 = this.d;
        if (z) {
            m7c.Z(r3cVar4, context, 2131231237, i5);
            k9c k9cVar = new k9c(context, this.parentLayout, 1);
            this.f = k9cVar;
            linearLayout2.addView(k9cVar, zdf.o(-1, -2));
            z4c z4cVar = new z4c(context);
            this.h = z4cVar;
            w2a K0 = j6c.K0(true);
            i7c M = m7c.M(i2);
            i7c M2 = m7c.M(j6c.c6);
            z4cVar.setBackground(K0);
            m7c.j(z4cVar, K0, M, M2, null);
            this.h.b(on6.M0(2131743321, null), false);
            linearLayout2.addView(this.h, zdf.o(-1, -2));
            this.h.setOnClickListener(new n0c(this, context, (byte) 4));
            r3c r3cVar5 = new r3c(context);
            this.n = r3cVar5;
            r3cVar5.setText(cm.V2(on6.M0(2131743320, null)));
            m7c.Z(this.n, context, 2131231238, i5);
            linearLayout2.addView(this.n, zdf.o(-1, -2));
        } else {
            m7c.Z(r3cVar4, context, 2131231238, i5);
        }
        TLRPC.TL_theme tL_theme = this.O;
        if (tL_theme != null) {
            this.J = true;
            this.b.setText(tL_theme.title);
            EditTextBoldCursor editTextBoldCursor7 = this.b;
            editTextBoldCursor7.setSelection(editTextBoldCursor7.length());
            this.a.setText(tL_theme.slug);
            EditTextBoldCursor editTextBoldCursor8 = this.a;
            editTextBoldCursor8.setSelection(editTextBoldCursor8.length());
            this.J = false;
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ee eeVar;
        ee eeVar2;
        int i3 = v18.N2;
        h6c h6cVar = this.N;
        i6c i6cVar = this.M;
        if (i == i3) {
            i6c i6cVar2 = (i6c) objArr[0];
            h6c h6cVar2 = (h6c) objArr[1];
            if (i6cVar2 == i6cVar && h6cVar2 == h6cVar && (eeVar2 = this.r) != null) {
                try {
                    eeVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                j6c.q(i6cVar, true, false);
                finishFragment();
            }
        } else if (i == v18.O2) {
            i6c i6cVar3 = (i6c) objArr[0];
            h6c h6cVar3 = (h6c) objArr[1];
            if (i6cVar3 == i6cVar && h6cVar3 == h6cVar && (eeVar = this.r) != null) {
                try {
                    eeVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
            }
        }
    }

    public final boolean g0(String str, boolean z) {
        hob hobVar = this.I;
        if (hobVar != null) {
            cm.r(hobVar);
            this.I = null;
            this.H = null;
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
                            ek.r0(this, on6.M0(2131743710, null), on6.M0(2131745100, null), null);
                            return false;
                        }
                        m0(j6c.j7, on6.M0(2131745100, null));
                        return false;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        if (z) {
                            ek.r0(this, on6.M0(2131743710, null), on6.M0(2131745103, null), null);
                            return false;
                        }
                        m0(j6c.j7, on6.M0(2131745103, null));
                        return false;
                    }
                }
            } else {
                m0(j6c.j7, on6.M0(2131745103, null));
                return false;
            }
        }
        if (str != null && str.length() >= 5) {
            if (str.length() > 64) {
                if (z) {
                    ek.r0(this, on6.M0(2131743710, null), on6.M0(2131745102, null), null);
                    return false;
                }
                m0(j6c.j7, on6.M0(2131745102, null));
                return false;
            }
            if (!z) {
                TLRPC.TL_theme tL_theme = this.O;
                if (str.equals((tL_theme == null || (r11 = tL_theme.slug) == null) ? "" : "")) {
                    m0(j6c.q6, on6.a0("SetUrlAvailable", null, 2131745106, str));
                    return true;
                }
                m0(j6c.z6, on6.M0(2131745105, null));
                this.H = str;
                hob hobVar2 = new hob(this, str, (byte) 22);
                this.I = hobVar2;
                cm.g3(hobVar2, 300L);
            }
            return true;
        } else if (z) {
            ek.r0(this, on6.M0(2131743710, null), on6.M0(2131745101, null), null);
            return false;
        } else {
            m0(j6c.j7, on6.M0(2131745101, null));
            return false;
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.e6));
        arrayList.add(new o7c(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f6));
        arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Pc));
        arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Qc));
        arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Fd));
        arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Lb));
        arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Hd));
        arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Nb));
        arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Jd));
        arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ob));
        arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ld));
        arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Qb));
        arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Yd));
        arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.dc));
        arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Zd));
        arrayList.add(new o7c(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Yb));
        return arrayList;
    }

    public final void h0(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new x9b(this, str, (byte) 14), 2);
    }

    public final void i0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            pj4.g(e, true);
        }
        j6c.H1(this.M, this.N, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void j0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            pj4.g(e, true);
        }
        ek.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    public final void k0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void l0() {
        if (!g0(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            ek.r0(this, on6.M0(2131743710, null), on6.M0(2131743697, null), null);
            return;
        }
        boolean z = this.L;
        TLRPC.TL_theme tL_theme = this.O;
        if (z) {
            String str = tL_theme.title;
            ee eeVar = new ee(3, null, getParentActivity());
            this.r = eeVar;
            eeVar.setOnCancelListener(new Object());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            i6c i6cVar = this.M;
            i6cVar.a = obj;
            i6cVar.J.slug = this.a.getText().toString();
            j6c.v1(i6cVar, true, true, true);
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
        this.r = new ee(3, null, getParentActivity());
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
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new x9b(this, updatetheme, (byte) 15), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new dv0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void m0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        r3c r3cVar = this.e;
        boolean z = this.L;
        if (isEmpty) {
            r3cVar.setVisibility(8);
            r3c r3cVar2 = this.d;
            if (z) {
                m7c.Z(r3cVar2, getParentActivity(), 2131231237, j6c.V6);
                return;
            } else {
                m7c.Z(r3cVar2, getParentActivity(), 2131231238, j6c.V6);
                return;
            }
        }
        r3cVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        r3c r3cVar3 = this.d;
        if (z) {
            m7c.Z(r3cVar3, getParentActivity(), 2131231239, j6c.V6);
        } else {
            r3cVar3.setBackgroundDrawable(null);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v18.N2);
        getNotificationCenter().b(this, v18.O2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v18.N2);
        getNotificationCenter().n(this, v18.O2);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (!ep7.e1().getBoolean("view_animations", true) && this.L) {
            this.a.requestFocus();
            cm.H3(this.a);
        }
        cm.Y2(getParentActivity(), this.classGuid);
        cm.B2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                m7c.l(editTextBoldCursor, 30, j6c.A6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                m7c.l(editTextBoldCursor2, 30, j6c.A6, null);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !this.L) {
            this.a.requestFocus();
            cm.H3(this.a);
        }
    }
}
