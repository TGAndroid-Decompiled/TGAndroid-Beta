package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewSwitcher;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import j$.util.Collection;
import j$.util.Comparator$CC;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_sendChangePhoneCode;
import org.telegram.tlgen.TLMethod_auth_initPasskeyLogin;
import org.telegram.tlgen.TLMethod_auth_sendCode;
import org.telegram.tlgen.TLMethod_help_getAppConfig;
import org.telegram.tlgen.TLMethod_help_getCountriesList;
import org.telegram.tlgen.TLMethod_help_getNearestDc;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.LaunchActivity;
public final class dv6 extends o6b implements AdapterView.OnItemSelectedListener, f38 {
    public static final int n0 = 0;
    public final jl2 H;
    public byte I;
    public e33 J;
    public final ArrayList K;
    public final HashMap L;
    public final HashMap M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public int S;
    public long T;
    public Toast U;
    public String V;
    public int W;
    public final bv6 a;
    public String a0;
    public final bv6 b;
    public boolean b0;
    public final TextView c;
    public boolean c0;
    public final h7c d;
    public boolean d0;
    public final ab8 e;
    public boolean e0;
    public final ab8 f;
    public boolean f0;
    public CancellationTokenSource g0;
    public final TextView h;
    public ef h0;
    public ef i0;
    public boolean j0;
    public boolean k0;
    public rl7 l0;
    public final ev6 m0;
    public final vj6 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final jl2 y;

    public dv6(ev6 ev6Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        this.m0 = ev6Var;
        this.I = (byte) 0;
        this.K = new ArrayList();
        this.L = new HashMap();
        this.M = new HashMap();
        this.N = false;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.S = 0;
        this.T = 0L;
        this.W = -1;
        this.j0 = false;
        this.k0 = false;
        setOrientation(1);
        setGravity(17);
        TextView textView = new TextView(context);
        this.c = textView;
        ax2.t(textView, 1, 18.0f);
        if (ev6Var.J == 2) {
            i = 2131752481;
        } else {
            i = 2131742149;
        }
        textView.setText(xo6.M0(i, null));
        textView.setGravity(17);
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView, mgf.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        textView.setOnClickListener(new r46(this, context, (byte) 13));
        vj6 vj6Var = new vj6(context, null);
        this.n = vj6Var;
        if (ev6Var.J == 2) {
            i2 = 2131752482;
        } else {
            i2 = 2131744357;
        }
        vj6Var.setText(xo6.M0(i2, null));
        vj6Var.setTextSize(1, 14.0f);
        vj6Var.setGravity(17);
        vj6Var.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(vj6Var, mgf.t(-1, -2, 1, 32, 8, 32, 0));
        ?? viewSwitcher = new ViewSwitcher(context);
        this.d = viewSwitcher;
        viewSwitcher.setFactory(new br3(context, (byte) 1));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, 2130772019);
        loadAnimation.setInterpolator(zz3.e);
        viewSwitcher.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(2131232204);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView((View) viewSwitcher, mgf.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, mgf.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        ab8 ab8Var = new ab8(context, null);
        this.e = ab8Var;
        ab8Var.setText(xo6.M0(2131751677, null));
        ab8Var.addView(linearLayout, mgf.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        ab8Var.setForceUseCenter(true);
        ab8Var.setFocusable(true);
        ab8Var.setContentDescription(xo6.M0(2131751677, null));
        ab8Var.setOnFocusChangeListener(new qv0(this, (byte) 13));
        addView(ab8Var, mgf.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        ab8Var.setOnClickListener(new View.OnClickListener(this) {
            public final dv6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                d61 d61Var;
                String str;
                int i5;
                int i6;
                byte b = r2;
                dv6 dv6Var = this.b;
                switch (b) {
                    case 0:
                        ev6 ev6Var2 = dv6Var.m0;
                        if (ev6Var2.getParentActivity() != null) {
                            boolean z = !ev6Var2.H;
                            ev6Var2.H = z;
                            ((jl2) view).c(z, true);
                            boolean z2 = ev6Var2.H;
                            if6 if6Var = ev6Var2.d0;
                            if (z2) {
                                d61Var = new d61(if6Var, null);
                                str = "SyncContactsOn";
                                i5 = 2131743736;
                                i6 = 2131623992;
                            } else {
                                d61Var = new d61(if6Var, null);
                                str = "SyncContactsOff";
                                i5 = 2131743737;
                                i6 = 2131623991;
                            }
                            ax2.v(str, i5, d61Var, i6, 36);
                            return;
                        }
                        return;
                    case 1:
                        ev6 ev6Var3 = dv6Var.m0;
                        if (ev6Var3.getParentActivity() != null) {
                            boolean z3 = !ev6Var3.I;
                            ev6Var3.I = z3;
                            ((jl2) view).c(z3, true);
                            if (ev6Var3.getConnectionsManager().isTestBackend() != ev6Var3.I) {
                                ev6Var3.getConnectionsManager().switchBackend(false);
                                pq7 messagesController = ev6Var3.getMessagesController();
                                messagesController.getConnectionsManager().sendRequest(new TLMethod_help_getAppConfig(), new zk7(messagesController, (byte) 24), 10);
                            }
                            dv6Var.r();
                            return;
                        }
                        return;
                    default:
                        i33 i33Var = new i33(dv6Var.K, true);
                        i33Var.r = new zu6(dv6Var);
                        dv6Var.m0.presentFragment(i33Var);
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ab8 ab8Var2 = new ab8(context, null);
        this.f = ab8Var2;
        ab8Var2.addView(linearLayout2, mgf.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        ab8Var2.setText(xo6.M0(2131746852, null));
        addView(ab8Var2, mgf.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, mgf.o(-2, -2));
        bv6 bv6Var = new bv6(this, context, (byte) 0);
        this.a = bv6Var;
        bv6Var.setInputType(3);
        bv6Var.setCursorSize(cn.M(20.0f));
        bv6Var.setCursorWidth(1.5f);
        bv6Var.setPadding(cn.M(10.0f), 0, 0, 0);
        bv6Var.setTextSize(1, 16.0f);
        bv6Var.setMaxLines(1);
        bv6Var.setGravity(19);
        bv6Var.setImeOptions(268435461);
        bv6Var.setBackground(null);
        bv6Var.setShowSoftInputOnFocus(cn.E1());
        bv6Var.setContentDescription(xo6.M0(2131748376, null));
        linearLayout2.addView(bv6Var, mgf.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        bv6Var.addTextChangedListener(new os6(this, (byte) 3));
        bv6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final dv6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                dv6 dv6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        su6 su6Var = dv6Var.m0.f0;
                        if (su6Var != null) {
                            su6Var.h.callOnClick();
                        } else {
                            dv6Var.h(null);
                        }
                        return true;
                    default:
                        bv6 bv6Var2 = dv6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        bv6Var2.requestFocus();
                        bv6Var2.setSelection(bv6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = mgf.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, cn.M(0.5f));
        linearLayout2.addView(view, k);
        bv6 bv6Var2 = new bv6(this, context, (byte) 1);
        this.b = bv6Var2;
        bv6Var2.setInputType(3);
        bv6Var2.setPadding(0, 0, 0, 0);
        bv6Var2.setCursorSize(cn.M(20.0f));
        bv6Var2.setCursorWidth(1.5f);
        bv6Var2.setTextSize(1, 16.0f);
        bv6Var2.setMaxLines(1);
        bv6Var2.setGravity(19);
        bv6Var2.setImeOptions(268435461);
        bv6Var2.setBackground(null);
        bv6Var2.setShowSoftInputOnFocus(cn.E1());
        bv6Var2.setContentDescription(xo6.M0(2131746852, null));
        linearLayout2.addView(bv6Var2, mgf.c(36.0f, -1));
        bv6Var2.addTextChangedListener(new qo2(this, (byte) 1));
        bv6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final dv6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                dv6 dv6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        su6 su6Var = dv6Var.m0.f0;
                        if (su6Var != null) {
                            su6Var.h.callOnClick();
                        } else {
                            dv6Var.h(null);
                        }
                        return true;
                    default:
                        bv6 bv6Var22 = dv6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        bv6Var22.requestFocus();
                        bv6Var22.setSelection(bv6Var22.length());
                        return true;
                }
            }
        });
        int i5 = 56;
        if (ev6Var.y && ev6Var.J == 0) {
            jl2 jl2Var = new jl2(context, 2);
            this.y = jl2Var;
            jl2Var.e(xo6.M0(2131743744, "SyncContacts"), "", ev6Var.H, false, false);
            if (xo6.a0 && cn.Q1()) {
                i4 = 56;
            } else {
                i4 = 0;
            }
            addView(jl2Var, mgf.t(-2, -1, 51, 16, 0, 16 + i4, 0));
            jl2Var.setOnClickListener(new View.OnClickListener(this) {
                public final dv6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    d61 d61Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    dv6 dv6Var = this.b;
                    switch (b) {
                        case 0:
                            ev6 ev6Var2 = dv6Var.m0;
                            if (ev6Var2.getParentActivity() != null) {
                                boolean z = !ev6Var2.H;
                                ev6Var2.H = z;
                                ((jl2) view2).c(z, true);
                                boolean z2 = ev6Var2.H;
                                if6 if6Var = ev6Var2.d0;
                                if (z2) {
                                    d61Var = new d61(if6Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743736;
                                    i6 = 2131623992;
                                } else {
                                    d61Var = new d61(if6Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743737;
                                    i6 = 2131623991;
                                }
                                ax2.v(str, i52, d61Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            ev6 ev6Var3 = dv6Var.m0;
                            if (ev6Var3.getParentActivity() != null) {
                                boolean z3 = !ev6Var3.I;
                                ev6Var3.I = z3;
                                ((jl2) view2).c(z3, true);
                                if (ev6Var3.getConnectionsManager().isTestBackend() != ev6Var3.I) {
                                    ev6Var3.getConnectionsManager().switchBackend(false);
                                    pq7 messagesController = ev6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new TLMethod_help_getAppConfig(), new zk7(messagesController, (byte) 24), 10);
                                }
                                dv6Var.r();
                                return;
                            }
                            return;
                        default:
                            i33 i33Var = new i33(dv6Var.K, true);
                            i33Var.r = new zu6(dv6Var);
                            dv6Var.m0.presentFragment(i33Var);
                            return;
                    }
                }
            });
            i3 = 48;
        } else {
            i3 = 72;
        }
        boolean z = g41.a;
        if (ev6Var.J == 0) {
            jl2 jl2Var2 = new jl2(context, 2);
            this.H = jl2Var2;
            String M0 = xo6.M0(2131751529, null);
            boolean isTestBackend = ev6Var.getConnectionsManager().isTestBackend();
            ev6Var.I = isTestBackend;
            jl2Var2.e(M0, "", isTestBackend, false, false);
            addView(jl2Var2, mgf.t(-2, -1, 51, 16, 0, 16 + ((xo6.a0 && cn.Q1()) ? i5 : 0), 0));
            i3 -= 24;
            jl2Var2.setOnClickListener(new View.OnClickListener(this) {
                public final dv6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    d61 d61Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    dv6 dv6Var = this.b;
                    switch (b) {
                        case 0:
                            ev6 ev6Var2 = dv6Var.m0;
                            if (ev6Var2.getParentActivity() != null) {
                                boolean z2 = !ev6Var2.H;
                                ev6Var2.H = z2;
                                ((jl2) view2).c(z2, true);
                                boolean z22 = ev6Var2.H;
                                if6 if6Var = ev6Var2.d0;
                                if (z22) {
                                    d61Var = new d61(if6Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743736;
                                    i6 = 2131623992;
                                } else {
                                    d61Var = new d61(if6Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743737;
                                    i6 = 2131623991;
                                }
                                ax2.v(str, i52, d61Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            ev6 ev6Var3 = dv6Var.m0;
                            if (ev6Var3.getParentActivity() != null) {
                                boolean z3 = !ev6Var3.I;
                                ev6Var3.I = z3;
                                ((jl2) view2).c(z3, true);
                                if (ev6Var3.getConnectionsManager().isTestBackend() != ev6Var3.I) {
                                    ev6Var3.getConnectionsManager().switchBackend(false);
                                    pq7 messagesController = ev6Var3.getMessagesController();
                                    messagesController.getConnectionsManager().sendRequest(new TLMethod_help_getAppConfig(), new zk7(messagesController, (byte) 24), 10);
                                }
                                dv6Var.r();
                                return;
                            }
                            return;
                        default:
                            i33 i33Var = new i33(dv6Var.K, true);
                            i33Var.r = new zu6(dv6Var);
                            dv6Var.m0.presentFragment(i33Var);
                            return;
                    }
                }
            });
        }
        if (i3 > 0 && !cn.Q1()) {
            View space = new Space(context);
            space.setMinimumHeight(cn.M(i3));
            addView(space, mgf.o(-2, -2));
        }
        HashMap hashMap = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                ?? obj = new Object();
                obj.a = split[2];
                String str = split[0];
                obj.c = str;
                obj.d = split[1];
                if (!TextUtils.equals(str, "FT")) {
                    String i0 = xo6.i0(2131750439, obj.d);
                    if (!TextUtils.isEmpty(i0) && !TextUtils.equals(obj.d, i0)) {
                        obj.b = obj.a;
                        obj.a = i0;
                    }
                }
                this.K.add(0, obj);
                List list = (List) this.L.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.L;
                    String str2 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str2, arrayList);
                    list = arrayList;
                }
                list.add(obj);
                if (split.length > 3) {
                    this.M.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        Collections.sort(this.K, Comparator$CC.comparing(new m20((byte) 10)));
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
        ConnectionsManager.getInstance(ev6Var.getAccountInstance().a).sendRequest(new TLMethod_help_getNearestDc(), new q34(this, hashMap, (byte) 23), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.I = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            bv6 bv6Var3 = this.b;
            bv6Var3.setSelection(bv6Var3.length());
        } else {
            this.a.requestFocus();
        }
        r();
    }

    public void setCountryButtonText(CharSequence charSequence) {
        int i;
        boolean z;
        float f;
        Context context = a.b;
        if (this.d.getCurrentView().getText() != null && charSequence == null) {
            i = 2130772021;
        } else {
            i = 2130772020;
        }
        Animation loadAnimation = AnimationUtils.loadAnimation(context, i);
        loadAnimation.setInterpolator(zz3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        h7c h7cVar = this.d;
        if ((!TextUtils.isEmpty(charSequence) || !TextUtils.isEmpty(text)) && !Objects.equals(text, charSequence)) {
            z = true;
        } else {
            z = false;
        }
        h7cVar.a(charSequence, z, false);
        ab8 ab8Var = this.e;
        if (charSequence != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ab8Var.b(f, f, true);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void d() {
        this.Q = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == j38.r4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = j38.K2;
        if (i == i5) {
            ev6 ev6Var = this.m0;
            i3 = ((e) ev6Var).currentAccount;
            if (i2 == i3 && this.e0) {
                this.e0 = false;
                i4 = ((e) ev6Var).currentAccount;
                j38.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override
    public final void e() {
        int i;
        rl7 rl7Var = this.l0;
        if (rl7Var != null) {
            rl7Var.run();
            this.l0 = null;
        }
        this.f0 = true;
        if (this.e0) {
            this.e0 = false;
            i = ((e) this.m0).currentAccount;
            j38.f(i).n(this, j38.K2);
        }
        CancellationTokenSource cancellationTokenSource = this.g0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.g0 = null;
        }
        ef efVar = this.h0;
        if (efVar != null) {
            efVar.dismiss();
            this.h0 = null;
        }
        ef efVar2 = this.i0;
        if (efVar2 != null) {
            efVar2.dismiss();
            this.i0 = null;
        }
    }

    @Override
    public String getHeaderName() {
        return xo6.M0(2131742139, "YourPhone");
    }

    @Override
    public final void h(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i;
        int i2;
        TL_account.inputSimStatus inputsimstatus;
        TLMethod_auth_sendCode tLMethod_auth_sendCode;
        int i3;
        boolean z8;
        if (this.m0.getParentActivity() != null && !this.Q && !this.m0.x0) {
            boolean z9 = g41.a;
            tk4.b("sim status = " + ((TelephonyManager) a.b.getSystemService("phone")).getSimState());
            if (this.a.length() != 0 && this.b.length() != 0) {
                String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                if (!this.R) {
                    Point point = cn.q;
                    if (point.x > point.y && !this.m0.H1() && this.m0.W.J() > cn.M(20.0f)) {
                        ev6 ev6Var = this.m0;
                        ev6Var.X = new tu6(this, (byte) 1);
                        cn.x1(ev6Var.fragmentView);
                        return;
                    }
                    ev6 ev6Var2 = this.m0;
                    Context context = this.m0.fragmentView.getContext();
                    ev6 ev6Var3 = this.m0;
                    ev6Var2.f0 = new su6(context, (ViewGroup) ev6Var3.fragmentView, ev6Var3.R, str2, new ei3(this));
                    su6 su6Var = this.m0.f0;
                    su6Var.getClass();
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                    duration.addListener(new ru6(su6Var, (byte) 0));
                    duration.addUpdateListener(new ou6(su6Var, (byte) 1));
                    duration.setInterpolator(m93.f);
                    duration.start();
                    return;
                }
                this.R = false;
                su6 su6Var2 = this.m0.f0;
                if (su6Var2 != null) {
                    int i4 = su6.J;
                    su6Var2.a();
                }
                boolean P1 = cn.P1();
                if (P1) {
                    if (this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (this.m0.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    int i5 = Build.VERSION.SDK_INT;
                    if (i5 >= 28 && this.m0.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (i5 >= 26 && this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    ev6 ev6Var4 = this.m0;
                    z = P1;
                    if (ev6Var4.w) {
                        ev6Var4.r.clear();
                        if (!z3) {
                            this.m0.r.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z4) {
                            this.m0.r.add("android.permission.CALL_PHONE");
                        }
                        if (!z5) {
                            this.m0.r.add("android.permission.READ_CALL_LOG");
                        }
                        if (!z8 && i5 >= 26) {
                            this.m0.r.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.m0.r.isEmpty()) {
                            SharedPreferences f1 = pq7.f1();
                            if (!f1.getBoolean("firstlogin", true) && !this.m0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.m0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                                try {
                                    this.m0.getParentActivity().requestPermissions((String[]) this.m0.r.toArray(new String[0]), 6);
                                    return;
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                    return;
                                }
                            }
                            f1.edit().putBoolean("firstlogin", false).commit();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.m0.getParentActivity());
                            alertDialog$Builder.j(xo6.M0(2131751694, "Continue"), null);
                            int i6 = 2131623958;
                            if (!z3 && (!z4 || !z5)) {
                                alertDialog$Builder.a.X = xo6.M0(2131754227, "AllowReadCallAndLog");
                            } else if (z4 && z5) {
                                alertDialog$Builder.a.X = xo6.M0(2131754228, "AllowReadCall");
                                i6 = 2131624083;
                            } else {
                                alertDialog$Builder.a.X = xo6.M0(2131754226, "AllowReadCallLog");
                            }
                            int i7 = l8c.F5;
                            alertDialog$Builder.l(i6, 46, l8c.v0(null, i7, false), null);
                            alertDialog$Builder.m(i7, null);
                            ev6 ev6Var5 = this.m0;
                            ev6Var5.h = ev6Var5.showDialog(alertDialog$Builder.a);
                            this.R = true;
                            return;
                        }
                    }
                    z2 = true;
                } else {
                    z = P1;
                    z2 = true;
                    z3 = true;
                    z4 = true;
                    z5 = true;
                }
                if (this.I == z2) {
                    this.m0.P1(xo6.M0(2131745629, null), xo6.M0(2131752057, "ChooseCountry"));
                    this.m0.O1(false, z2);
                    return;
                }
                String str3 = "";
                String i8 = ao8.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
                ev6 ev6Var6 = this.m0;
                if (ev6Var6.J == 0 && (ev6Var6.getParentActivity() instanceof LaunchActivity)) {
                    for (int i9 = 0; i9 < 4; i9++) {
                        hwc h = hwc.h(i9);
                        if (h.o() && PhoneNumberUtils.compare(i8, h.f().phone)) {
                            boolean isTestBackend = ConnectionsManager.getInstance(i9).isTestBackend();
                            ev6 ev6Var7 = this.m0;
                            if (isTestBackend == ev6Var7.I) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ev6Var7.getParentActivity());
                                alertDialog$Builder2.a.V = xo6.M0(2131689472, null);
                                alertDialog$Builder2.a.X = xo6.M0(2131754704, "AccountAlreadyLoggedIn");
                                alertDialog$Builder2.j(xo6.M0(2131754689, "AccountSwitch"), new ri(this, i9, (byte) 13));
                                alertDialog$Builder2.g(xo6.M0(2131747393, "OK"), null);
                                this.m0.showDialog(alertDialog$Builder2.a);
                                this.m0.O1(false, true);
                                return;
                            }
                        }
                    }
                }
                ArrayList arrayList = null;
                TLRPC.TL_codeSettings tL_codeSettings = new TLRPC.TL_codeSettings();
                if (z && z3 && z4 && z5) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                tL_codeSettings.allow_flashcall = z6;
                if (z && z3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                tL_codeSettings.allow_missed_call = z7;
                boolean hasServices = b.b.hasServices();
                tL_codeSettings.allow_firebase = hasServices;
                tL_codeSettings.allow_app_hash = hasServices;
                if (this.m0.r0 || TextUtils.isEmpty(g41.f)) {
                    tL_codeSettings.allow_firebase = false;
                }
                ArrayList b = k70.b();
                if (b != null) {
                    for (int i10 = 0; i10 < b.size(); i10++) {
                        if (((TLRPC.TL_auth_authorization) b.get(i10)).future_auth_token != null) {
                            if (tL_codeSettings.logout_tokens == null) {
                                tL_codeSettings.logout_tokens = new ArrayList<>();
                            }
                            boolean z10 = g41.a;
                            tk4.b("login token to check ".concat(new String(((TLRPC.TL_auth_authorization) b.get(i10)).future_auth_token, StandardCharsets.UTF_8)));
                            tL_codeSettings.logout_tokens.add(((TLRPC.TL_auth_authorization) b.get(i10)).future_auth_token);
                            if (tL_codeSettings.logout_tokens.size() >= 20) {
                                break;
                            }
                        }
                    }
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
                int i11 = sharedPreferences.getInt("count", 0);
                if (i11 != 0) {
                    arrayList = new ArrayList();
                    int i12 = 0;
                    while (i12 < i11) {
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        SerializedData serializedData = new SerializedData(Utilities.v(sharedPreferences.getString("log_out_token_" + i12, str3)));
                        String str4 = str3;
                        TLRPC.TL_auth_loggedOut TLdeserialize = TLRPC.TL_auth_loggedOut.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                        if (TLdeserialize != null) {
                            arrayList.add(TLdeserialize);
                        }
                        i12++;
                        sharedPreferences = sharedPreferences2;
                        str3 = str4;
                    }
                }
                if (arrayList != null) {
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        ArrayList<byte[]> arrayList2 = tL_codeSettings.logout_tokens;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                            tL_codeSettings.logout_tokens = arrayList2;
                        }
                        arrayList2.add(((TLRPC.TL_auth_loggedOut) arrayList.get(i13)).future_auth_token);
                        if (tL_codeSettings.logout_tokens.size() >= 20) {
                            break;
                        }
                    }
                    SharedPreferences sharedPreferences3 = a.b.getSharedPreferences("saved_tokens", 0);
                    ArrayList arrayList3 = new ArrayList();
                    sharedPreferences3.edit().clear().apply();
                    System.currentTimeMillis();
                    for (int i14 = 0; i14 < Math.min(20, arrayList.size()); i14++) {
                        arrayList3.add((TLRPC.TL_auth_loggedOut) arrayList.get(i14));
                    }
                    if (arrayList3.size() > 0) {
                        SharedPreferences.Editor edit = sharedPreferences3.edit();
                        edit.putInt("count", arrayList3.size());
                        for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                            SerializedData serializedData2 = new SerializedData(((TLRPC.TL_auth_loggedOut) arrayList3.get(i15)).getObjectSize());
                            ((TLRPC.TL_auth_loggedOut) arrayList3.get(i15)).serializeToStream(serializedData2);
                            edit.putString("log_out_token_" + i15, Utilities.f(serializedData2.toByteArray()));
                        }
                        edit.apply();
                    }
                }
                if (tL_codeSettings.logout_tokens != null) {
                    tL_codeSettings.flags |= 64;
                }
                SharedPreferences sharedPreferences4 = a.b.getSharedPreferences("mainconfig", 0);
                sharedPreferences4.edit().remove("sms_hash_code").apply();
                if (tL_codeSettings.allow_app_hash) {
                    SharedPreferences.Editor edit2 = sharedPreferences4.edit();
                    a.t();
                    edit2.putString("sms_hash", "O2P2z+/jBpJ").apply();
                } else {
                    sharedPreferences4.edit().remove("sms_hash").apply();
                }
                if (tL_codeSettings.allow_flashcall) {
                    try {
                        HashSet G1 = this.m0.G1();
                        if (!G1.isEmpty()) {
                            tL_codeSettings.unknown_number = false;
                            tL_codeSettings.current_number = Collection.EL.stream(G1).anyMatch(new oc6(i8, (byte) 1));
                        } else {
                            tL_codeSettings.unknown_number = true;
                            if (hwc.c() > 0) {
                                tL_codeSettings.allow_flashcall = false;
                            } else {
                                tL_codeSettings.current_number = false;
                            }
                        }
                    } catch (Exception e2) {
                        tL_codeSettings.unknown_number = true;
                        tk4.g(e2, true);
                    }
                }
                ev6 ev6Var8 = this.m0;
                if (ev6Var8.J != 2) {
                    i = ((e) ev6Var8).currentAccount;
                    ConnectionsManager.getInstance(i).cleanup(false);
                    TLMethod_auth_sendCode tLMethod_auth_sendCode2 = new TLMethod_auth_sendCode();
                    tLMethod_auth_sendCode2.api_hash = g41.e;
                    tLMethod_auth_sendCode2.api_id = g41.d;
                    tLMethod_auth_sendCode2.phone_number = i8;
                    i2 = ((e) this.m0).currentAccount;
                    k4b n = k4b.n(i2);
                    if (i8.equals(this.a0) || n.q(i8)) {
                        int i16 = -1;
                        o4b d = p4b.d(-1, a.b, i8);
                        if (!d.b && (inputsimstatus = d.a) != null) {
                            inputsimstatus.fresh = true;
                        } else {
                            Context context2 = a.b;
                            TL_account.inputSimStatus inputsimstatus2 = new TL_account.inputSimStatus();
                            inputsimstatus2.status = new TL_account.simMatchStatusUnsupported();
                            inputsimstatus2.env = p4b.e(context2);
                            inputsimstatus2.active_subscription_count = 0;
                            inputsimstatus2.flags |= 16;
                            inputsimstatus = inputsimstatus2;
                        }
                        inputsimstatus.trigger = "login";
                        inputsimstatus.seq = Math.max(System.currentTimeMillis(), n.N + 1);
                        inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                        n.N = inputsimstatus.seq;
                        TL_account.inputSimStatus inputsimstatus3 = d.a;
                        if (inputsimstatus3 != null && (inputsimstatus3.flags & 2) != 0) {
                            i16 = inputsimstatus3.matched_subscription_id;
                        }
                        n.O = i16;
                        n.P = i8;
                        n.v("login snapshot: ".concat(k4b.f(inputsimstatus)));
                        tL_codeSettings.sim_status = inputsimstatus;
                    }
                    tLMethod_auth_sendCode2.settings = tL_codeSettings;
                    tLMethod_auth_sendCode = tLMethod_auth_sendCode2;
                } else {
                    TLMethod_account_sendChangePhoneCode tLMethod_account_sendChangePhoneCode = new TLMethod_account_sendChangePhoneCode();
                    tLMethod_account_sendChangePhoneCode.phone_number = i8;
                    tLMethod_account_sendChangePhoneCode.settings = tL_codeSettings;
                    tLMethod_auth_sendCode = tLMethod_account_sendChangePhoneCode;
                }
                TLMethod_auth_sendCode tLMethod_auth_sendCode3 = tLMethod_auth_sendCode;
                Bundle bundle = new Bundle();
                bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
                try {
                    bundle.putString("ephone", "+" + ao8.i(this.a.getText().toString(), false) + " " + ao8.i(this.b.getText().toString(), false));
                } catch (Exception e3) {
                    tk4.g(e3, true);
                    bundle.putString("ephone", "+" + i8);
                }
                bundle.putString("phoneFormated", i8);
                e33 e33Var = this.J;
                if (e33Var != null) {
                    bundle.putString("country", e33Var.c);
                }
                this.Q = true;
                b73 b73Var = new b73((byte) 20, false);
                b73Var.d = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                b73Var.b = this.J;
                b73Var.c = (List) this.M.get(this.a.getText().toString());
                i3 = ((e) this.m0).currentAccount;
                this.m0.R1(ConnectionsManager.getInstance(i3).sendRequest(tLMethod_auth_sendCode3, new lq0(this, bundle, i8, b73Var, tL_codeSettings, tLMethod_auth_sendCode3, (byte) 2), 27), true);
                return;
            }
            ev6.U1(this.f, false);
        }
    }

    @Override
    public final void j() {
        p();
        jl2 jl2Var = this.y;
        if (jl2Var != null) {
            jl2Var.c(this.m0.H, false);
        }
        cn.h3(new tu6(this, (byte) 0), ev6.G0);
    }

    @Override
    public final void k(Bundle bundle) {
        String string = bundle.getString("phoneview_code");
        if (string != null) {
            this.a.setText(string);
        }
        String string2 = bundle.getString("phoneview_phone");
        if (string2 != null) {
            this.b.setText(string2);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String obj = this.a.getText().toString();
        if (obj.length() != 0) {
            bundle.putString("phoneview_code", obj);
        }
        String obj2 = this.b.getText().toString();
        if (obj2.length() != 0) {
            bundle.putString("phoneview_phone", obj2);
        }
    }

    public final boolean o() {
        ev6 ev6Var = this.m0;
        Activity parentActivity = ev6Var.getParentActivity();
        if (!this.f0 && !this.Q && ev6Var.a == 0 && parentActivity != null && !parentActivity.isFinishing()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.e().b(this, j38.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.e().n(this, j38.r4);
    }

    @Override
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.N) {
            this.N = false;
            return;
        }
        this.O = true;
        this.a.setText(((e33) this.K.get(i)).c);
        this.O = false;
    }

    public final void p() {
        boolean z;
        boolean z2;
        boolean z3;
        e33 e33Var;
        if (!this.c0 && this.m0.J == 0) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                if (cn.P1()) {
                    if (this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 26 && this.m0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    ev6 ev6Var = this.m0;
                    if (ev6Var.x && (!z || !z2)) {
                        ev6Var.s.clear();
                        if (!z) {
                            this.m0.s.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z2 && i >= 26) {
                            this.m0.s.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.m0.s.isEmpty()) {
                            this.m0.h0 = true;
                            new kt6(this, new ArrayList(this.m0.s), (byte) 7).run();
                            return;
                        }
                        return;
                    }
                    this.c0 = true;
                    if (!ev6Var.y && z && z2) {
                        this.a.setAlpha(0.0f);
                        this.b.setAlpha(0.0f);
                        String i2 = ao8.i(telephonyManager.getLine1Number(), false);
                        if (!TextUtils.isEmpty(i2)) {
                            int i3 = 4;
                            String str = null;
                            if (i2.length() > 4) {
                                while (true) {
                                    if (i3 >= 1) {
                                        String substring = i2.substring(0, i3);
                                        List list = (List) this.L.get(substring);
                                        if (list == null) {
                                            e33Var = null;
                                        } else if (list.size() > 1) {
                                            String string = pq7.f1().getString("phone_code_last_matched_" + substring, null);
                                            e33Var = (e33) list.get(list.size() - 1);
                                            if (string != null) {
                                                ArrayList arrayList = this.K;
                                                int size = arrayList.size();
                                                int i4 = 0;
                                                while (true) {
                                                    if (i4 >= size) {
                                                        break;
                                                    }
                                                    Object obj = arrayList.get(i4);
                                                    i4++;
                                                    e33 e33Var2 = (e33) obj;
                                                    if (Objects.equals(e33Var2.d, string)) {
                                                        e33Var = e33Var2;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            e33Var = (e33) list.get(0);
                                        }
                                        if (e33Var != null) {
                                            str = i2.substring(i3);
                                            this.a.setText(substring);
                                            z3 = true;
                                            break;
                                        }
                                        i3--;
                                    } else {
                                        z3 = false;
                                        break;
                                    }
                                }
                                if (!z3) {
                                    str = i2.substring(1);
                                    this.a.setText(i2.substring(0, 1));
                                }
                            }
                            if (str != null) {
                                this.b.requestFocus();
                                this.b.setText(str);
                                bv6 bv6Var = this.b;
                                bv6Var.setSelection(bv6Var.length());
                            }
                        }
                        if (this.b.length() > 0) {
                            AnimatorSet duration = new AnimatorSet().setDuration(300L);
                            bv6 bv6Var2 = this.a;
                            Property property = View.ALPHA;
                            duration.playTogether(ObjectAnimator.ofFloat(bv6Var2, property, 1.0f), ObjectAnimator.ofFloat(this.b, property, 1.0f));
                            duration.start();
                            this.R = true;
                            return;
                        }
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                    }
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public final void q() {
        String str;
        int i;
        String str2 = this.V;
        bv6 bv6Var = this.b;
        if (bv6Var.getText() == null) {
            str = "";
        } else {
            str = bv6Var.getText().toString().replace(" ", "");
        }
        HashMap hashMap = this.M;
        String str3 = null;
        if (hashMap.get(str2) != null && !((List) hashMap.get(str2)).isEmpty()) {
            List list = (List) hashMap.get(str2);
            if (!str.isEmpty()) {
                i = 0;
                while (i < list.size()) {
                    if (str.startsWith(((String) list.get(i)).replace(" ", "").replace("X", "").replace("0", ""))) {
                        break;
                    }
                    i++;
                }
            }
            i = -1;
            if (i == -1) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    String str4 = (String) list.get(i2);
                    if (str4.startsWith("X") || str4.startsWith("0")) {
                        i = i2;
                        break;
                    }
                }
                if (i == -1) {
                    i = 0;
                }
            }
            if (this.W != i) {
                String str5 = (String) ((List) hashMap.get(str2)).get(i);
                int selectionStart = bv6Var.getSelectionStart();
                int selectionEnd = bv6Var.getSelectionEnd();
                if (str5 != null) {
                    str3 = str5.replace('X', '0');
                }
                bv6Var.setHintText(str3);
                bv6Var.setSelection(Math.max(0, Math.min(bv6Var.length(), selectionStart)), Math.max(0, Math.min(bv6Var.length(), selectionEnd)));
                this.W = i;
            }
        } else if (this.W != -1) {
            int selectionStart2 = bv6Var.getSelectionStart();
            int selectionEnd2 = bv6Var.getSelectionEnd();
            bv6Var.setHintText((String) null);
            bv6Var.setSelection(selectionStart2, selectionEnd2);
            this.W = -1;
        }
    }

    public final void r() {
        String country;
        TLMethod_help_getCountriesList tLMethod_help_getCountriesList = new TLMethod_help_getCountriesList();
        if (xo6.D0().B != null) {
            country = xo6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tLMethod_help_getCountriesList.lang_code = country;
        this.m0.getConnectionsManager().sendRequest(tLMethod_help_getCountriesList, new yu6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        ev6 ev6Var = this.m0;
        if (ev6Var.J == 0 && !this.d0 && !this.f0 && !ev6Var.h0) {
            i = ((e) ev6Var).currentAccount;
            pq7 v1 = pq7.v1(i);
            if (!v1.I3) {
                if (!this.e0) {
                    this.e0 = true;
                    i2 = ((e) ev6Var).currentAccount;
                    j38.f(i2).a(this, j38.K2);
                    i3 = ((e) ev6Var).currentAccount;
                    ConnectionsManager.getInstance(i3).updateDcSettings();
                    return;
                }
                return;
            }
            this.d0 = true;
            boolean z = g41.j;
            if (z && v1.J3) {
                lq3 lq3Var = new lq3(this, (byte) 26);
                if (!z) {
                    lq3Var.a(Collections.EMPTY_LIST);
                    return;
                }
                xr4 xr4Var = bs4.a;
                if (xr4Var == null) {
                    Object b = hr4.c().b(xr4.class);
                    b.getClass();
                    xr4Var = (xr4) b;
                    bs4.a = xr4Var;
                }
                btd.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
                itd itdVar = new itd(kq2.b(0, 1));
                wrd wrdVar = ((btd) xr4Var).a;
                hk0 hk0Var = wrd.l;
                Log.i(hk0Var.b, hk0Var.b("Requesting verification support info.", new Object[0]));
                f4c b2 = g4c.b();
                b2.c = new pg4[]{r6e.a};
                b2.a = new red(itdVar, (byte) 12);
                b2.d = (char) 37303;
                Task e = wrdVar.e(0, b2.a());
                e.getClass();
                Task continueWithTask = e.continueWithTask(new Object());
                continueWithTask.getClass();
                continueWithTask.addOnSuccessListener(new oc((byte) 0), new yr4(lq3Var)).addOnFailureListener(new oc((byte) 0), new yr4(lq3Var));
                return;
            }
            t(false);
        }
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        rl7 rl7Var;
        ev6 ev6Var = this.m0;
        if (ev6Var.J == 0 && Build.VERSION.SDK_INT >= 28 && (z2 = g41.i) && !this.k0) {
            if (z || !this.j0) {
                this.k0 = true;
                this.j0 = true;
                final Context context = getContext();
                i = ((e) ev6Var).currentAccount;
                final xu6 xu6Var = new xu6(this, (byte) 0);
                if (!z2) {
                    rl7Var = null;
                } else {
                    context.getClass();
                    final j73 j73Var = new j73(context, (byte) 0);
                    final boolean[] zArr = new boolean[1];
                    TLMethod_auth_initPasskeyLogin tLMethod_auth_initPasskeyLogin = new TLMethod_auth_initPasskeyLogin();
                    tLMethod_auth_initPasskeyLogin.api_id = g41.d;
                    tLMethod_auth_initPasskeyLogin.api_hash = g41.e;
                    final Runnable[] runnableArr = {new yx2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_auth_initPasskeyLogin, new oc((byte) 0), new dyc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            kg8.b(zArr, xu6Var, z, j73Var, context, i, runnableArr, (TL_account.passkeyLoginOptions) obj, (TLRPC.TL_error) obj2);
                        }
                    }, 8), (byte) 6)};
                    rl7Var = new rl7(zArr, runnableArr, (byte) 2);
                }
                this.l0 = rl7Var;
            }
        }
    }

    public final void u(String str, e33 e33Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = xo6.E0(e33Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new d33((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) e33Var.a);
        setCountryButtonText(u24.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.V = str;
        this.W = -1;
        q();
    }

    @Override
    public final void updateColors() {
        this.c.setTextColor(l8c.v0(null, l8c.A6, false));
        int v0 = l8c.v0(null, l8c.x6, false);
        vj6 vj6Var = this.n;
        vj6Var.setTextColor(v0);
        vj6Var.setLinkTextColor(l8c.v0(null, l8c.Rc, false));
        int i = 0;
        while (true) {
            h7c h7cVar = this.d;
            if (i >= h7cVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) h7cVar.getChildAt(i);
            textView.setTextColor(l8c.v0(null, l8c.A6, false));
            textView.setHintTextColor(l8c.v0(null, l8c.B6, false));
            i++;
        }
        int i2 = l8c.B6;
        int v02 = l8c.v0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        ev6.B1(imageView, v02, i3, mode);
        this.w = v02;
        int themedColor = this.m0.getThemedColor(l8c.c6);
        ev6.C1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = l8c.A6;
        this.h.setTextColor(l8c.v0(null, i4, false));
        int v03 = l8c.v0(null, i4, false);
        bv6 bv6Var = this.a;
        bv6Var.setTextColor(v03);
        int i5 = l8c.f6;
        bv6Var.setCursorColor(l8c.v0(null, i5, false));
        this.r.setBackgroundColor(l8c.v0(null, l8c.e6, false));
        int v04 = l8c.v0(null, i4, false);
        bv6 bv6Var2 = this.b;
        bv6Var2.setTextColor(v04);
        bv6Var2.setHintTextColor(l8c.v0(null, i2, false));
        bv6Var2.setCursorColor(l8c.v0(null, i5, false));
        jl2 jl2Var = this.y;
        if (jl2Var != null) {
            int i6 = l8c.S6;
            int i7 = l8c.Q6;
            int i8 = l8c.R6;
            CheckBoxSquare checkBoxSquare = jl2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            jl2Var.g();
        }
        jl2 jl2Var2 = this.H;
        if (jl2Var2 != null) {
            int i9 = l8c.S6;
            int i10 = l8c.Q6;
            int i11 = l8c.R6;
            CheckBoxSquare checkBoxSquare2 = jl2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            jl2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    @Override
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
