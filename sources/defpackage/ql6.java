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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.LaunchActivity;
public final class ql6 extends usa implements AdapterView.OnItemSelectedListener, zr7 {
    public final ii2 E;
    public byte F;
    public d03 G;
    public final ArrayList H;
    public final HashMap I;
    public final HashMap J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public long Q;
    public Toast R;
    public String S;
    public int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final nl6 a;
    public boolean a0;
    public final nl6 b;
    public CancellationTokenSource b0;
    public final TextView c;
    public pd c0;
    public final tsb d;
    public pd d0;
    public final hz7 e;
    public boolean e0;
    public final hz7 f;
    public boolean f0;
    public zb7 g0;
    public final TextView h;
    public final rl6 h0;
    public final ma6 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final ii2 y;

    public ql6(rl6 rl6Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        this.h0 = rl6Var;
        this.F = (byte) 0;
        this.H = new ArrayList();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = false;
        this.P = 0;
        this.Q = 0L;
        this.T = -1;
        this.e0 = false;
        this.f0 = false;
        setOrientation(1);
        setGravity(17);
        TextView textView = new TextView(context);
        this.c = textView;
        wt2.t(textView, 1, 18.0f);
        if (rl6Var.G == 2) {
            i = 2131752511;
        } else {
            i = 2131742350;
        }
        textView.setText(of6.M0(i, null));
        textView.setGravity(17);
        textView.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView, sye.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        textView.setOnClickListener(new qz5(this, context, (byte) 10));
        ma6 ma6Var = new ma6(context, null);
        this.n = ma6Var;
        if (rl6Var.G == 2) {
            i2 = 2131752512;
        } else {
            i2 = 2131744550;
        }
        ma6Var.setText(of6.M0(i2, null));
        ma6Var.setTextSize(1, 14.0f);
        ma6Var.setGravity(17);
        ma6Var.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(ma6Var, sye.t(-1, -2, 1, 32, 8, 32, 0));
        ?? viewSwitcher = new ViewSwitcher(context);
        this.d = viewSwitcher;
        viewSwitcher.setFactory(new mm3(context, (byte) 1));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, 2130772019);
        loadAnimation.setInterpolator(fv3.e);
        viewSwitcher.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(2131232197);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView((View) viewSwitcher, sye.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, sye.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        hz7 hz7Var = new hz7(context, null);
        this.e = hz7Var;
        hz7Var.setText(of6.M0(2131751711, null));
        hz7Var.addView(linearLayout, sye.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        hz7Var.setForceUseCenter(true);
        hz7Var.setFocusable(true);
        hz7Var.setContentDescription(of6.M0(2131751711, null));
        hz7Var.setOnFocusChangeListener(new rt0(this, (byte) 13));
        addView(hz7Var, sye.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        hz7Var.setOnClickListener(new View.OnClickListener(this) {
            public final ql6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                b41 b41Var;
                String str;
                int i5;
                int i6;
                byte b = r2;
                ql6 ql6Var = this.b;
                switch (b) {
                    case 0:
                        rl6 rl6Var2 = ql6Var.h0;
                        if (rl6Var2.getParentActivity() != null) {
                            boolean z = !rl6Var2.E;
                            rl6Var2.E = z;
                            ((ii2) view).c(z, true);
                            boolean z2 = rl6Var2.E;
                            z56 z56Var = rl6Var2.a0;
                            if (z2) {
                                b41Var = new b41(z56Var, null);
                                str = "SyncContactsOn";
                                i5 = 2131743929;
                                i6 = 2131623992;
                            } else {
                                b41Var = new b41(z56Var, null);
                                str = "SyncContactsOff";
                                i5 = 2131743930;
                                i6 = 2131623991;
                            }
                            wt2.v(str, i5, b41Var, i6, 36);
                            return;
                        }
                        return;
                    case 1:
                        rl6 rl6Var3 = ql6Var.h0;
                        if (rl6Var3.getParentActivity() != null) {
                            boolean z3 = !rl6Var3.F;
                            rl6Var3.F = z3;
                            ((ii2) view).c(z3, true);
                            if (rl6Var3.getConnectionsManager().isTestBackend() != rl6Var3.F) {
                                rl6Var3.getConnectionsManager().switchBackend(false);
                            }
                            ql6Var.r();
                            return;
                        }
                        return;
                    default:
                        h03 h03Var = new h03(ql6Var.H, true);
                        h03Var.r = new ll6(ql6Var);
                        ql6Var.h0.presentFragment(h03Var);
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        hz7 hz7Var2 = new hz7(context, null);
        this.f = hz7Var2;
        hz7Var2.addView(linearLayout2, sye.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        hz7Var2.setText(of6.M0(2131747004, null));
        addView(hz7Var2, sye.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, sye.o(-2, -2));
        nl6 nl6Var = new nl6(this, context, (byte) 0);
        this.a = nl6Var;
        nl6Var.setInputType(3);
        nl6Var.setCursorSize(ol.M(20.0f));
        nl6Var.setCursorWidth(1.5f);
        nl6Var.setPadding(ol.M(10.0f), 0, 0, 0);
        nl6Var.setTextSize(1, 16.0f);
        nl6Var.setMaxLines(1);
        nl6Var.setGravity(19);
        nl6Var.setImeOptions(268435461);
        nl6Var.setBackground(null);
        nl6Var.setShowSoftInputOnFocus(ol.B1());
        nl6Var.setContentDescription(of6.M0(2131748483, null));
        linearLayout2.addView(nl6Var, sye.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        nl6Var.addTextChangedListener(new ol6(this, (byte) 0));
        nl6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final ql6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                ql6 ql6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        el6 el6Var = ql6Var.h0.c0;
                        if (el6Var != null) {
                            el6Var.h.callOnClick();
                        } else {
                            ql6Var.h(null);
                        }
                        return true;
                    default:
                        nl6 nl6Var2 = ql6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        nl6Var2.requestFocus();
                        nl6Var2.setSelection(nl6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = sye.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, ol.M(0.5f));
        linearLayout2.addView(view, k);
        nl6 nl6Var2 = new nl6(this, context, (byte) 1);
        this.b = nl6Var2;
        nl6Var2.setInputType(3);
        nl6Var2.setPadding(0, 0, 0, 0);
        nl6Var2.setCursorSize(ol.M(20.0f));
        nl6Var2.setCursorWidth(1.5f);
        nl6Var2.setTextSize(1, 16.0f);
        nl6Var2.setMaxLines(1);
        nl6Var2.setGravity(19);
        nl6Var2.setImeOptions(268435461);
        nl6Var2.setBackground(null);
        nl6Var2.setShowSoftInputOnFocus(ol.B1());
        nl6Var2.setContentDescription(of6.M0(2131747004, null));
        linearLayout2.addView(nl6Var2, sye.c(36.0f, -1));
        nl6Var2.addTextChangedListener(new pl2(this, (byte) 1));
        nl6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final ql6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                ql6 ql6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        el6 el6Var = ql6Var.h0.c0;
                        if (el6Var != null) {
                            el6Var.h.callOnClick();
                        } else {
                            ql6Var.h(null);
                        }
                        return true;
                    default:
                        nl6 nl6Var22 = ql6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        nl6Var22.requestFocus();
                        nl6Var22.setSelection(nl6Var22.length());
                        return true;
                }
            }
        });
        int i5 = 56;
        if (rl6Var.y && rl6Var.G == 0) {
            ii2 ii2Var = new ii2(context, 2);
            this.y = ii2Var;
            ii2Var.e(of6.M0(2131743937, "SyncContacts"), "", rl6Var.E, false, false);
            if (of6.a0 && ol.N1()) {
                i4 = 56;
            } else {
                i4 = 0;
            }
            addView(ii2Var, sye.t(-2, -1, 51, 16, 0, 16 + i4, 0));
            ii2Var.setOnClickListener(new View.OnClickListener(this) {
                public final ql6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    b41 b41Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    ql6 ql6Var = this.b;
                    switch (b) {
                        case 0:
                            rl6 rl6Var2 = ql6Var.h0;
                            if (rl6Var2.getParentActivity() != null) {
                                boolean z = !rl6Var2.E;
                                rl6Var2.E = z;
                                ((ii2) view2).c(z, true);
                                boolean z2 = rl6Var2.E;
                                z56 z56Var = rl6Var2.a0;
                                if (z2) {
                                    b41Var = new b41(z56Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743929;
                                    i6 = 2131623992;
                                } else {
                                    b41Var = new b41(z56Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743930;
                                    i6 = 2131623991;
                                }
                                wt2.v(str, i52, b41Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            rl6 rl6Var3 = ql6Var.h0;
                            if (rl6Var3.getParentActivity() != null) {
                                boolean z3 = !rl6Var3.F;
                                rl6Var3.F = z3;
                                ((ii2) view2).c(z3, true);
                                if (rl6Var3.getConnectionsManager().isTestBackend() != rl6Var3.F) {
                                    rl6Var3.getConnectionsManager().switchBackend(false);
                                }
                                ql6Var.r();
                                return;
                            }
                            return;
                        default:
                            h03 h03Var = new h03(ql6Var.H, true);
                            h03Var.r = new ll6(ql6Var);
                            ql6Var.h0.presentFragment(h03Var);
                            return;
                    }
                }
            });
            i3 = 48;
        } else {
            i3 = 72;
        }
        boolean z = d21.a;
        if (rl6Var.G == 0) {
            ii2 ii2Var2 = new ii2(context, 2);
            this.E = ii2Var2;
            String M0 = of6.M0(2131751563, null);
            boolean isTestBackend = rl6Var.getConnectionsManager().isTestBackend();
            rl6Var.F = isTestBackend;
            ii2Var2.e(M0, "", isTestBackend, false, false);
            addView(ii2Var2, sye.t(-2, -1, 51, 16, 0, 16 + ((of6.a0 && ol.N1()) ? i5 : 0), 0));
            i3 -= 24;
            ii2Var2.setOnClickListener(new View.OnClickListener(this) {
                public final ql6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    b41 b41Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    ql6 ql6Var = this.b;
                    switch (b) {
                        case 0:
                            rl6 rl6Var2 = ql6Var.h0;
                            if (rl6Var2.getParentActivity() != null) {
                                boolean z2 = !rl6Var2.E;
                                rl6Var2.E = z2;
                                ((ii2) view2).c(z2, true);
                                boolean z22 = rl6Var2.E;
                                z56 z56Var = rl6Var2.a0;
                                if (z22) {
                                    b41Var = new b41(z56Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743929;
                                    i6 = 2131623992;
                                } else {
                                    b41Var = new b41(z56Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743930;
                                    i6 = 2131623991;
                                }
                                wt2.v(str, i52, b41Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            rl6 rl6Var3 = ql6Var.h0;
                            if (rl6Var3.getParentActivity() != null) {
                                boolean z3 = !rl6Var3.F;
                                rl6Var3.F = z3;
                                ((ii2) view2).c(z3, true);
                                if (rl6Var3.getConnectionsManager().isTestBackend() != rl6Var3.F) {
                                    rl6Var3.getConnectionsManager().switchBackend(false);
                                }
                                ql6Var.r();
                                return;
                            }
                            return;
                        default:
                            h03 h03Var = new h03(ql6Var.H, true);
                            h03Var.r = new ll6(ql6Var);
                            ql6Var.h0.presentFragment(h03Var);
                            return;
                    }
                }
            });
        }
        if (i3 > 0 && !ol.N1()) {
            View space = new Space(context);
            space.setMinimumHeight(ol.M(i3));
            addView(space, sye.o(-2, -2));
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
                    String i0 = of6.i0(2131750473, obj.d);
                    if (!TextUtils.isEmpty(i0) && !TextUtils.equals(obj.d, i0)) {
                        obj.b = obj.a;
                        obj.a = i0;
                    }
                }
                this.H.add(0, obj);
                List list = (List) this.I.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.I;
                    String str2 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str2, arrayList);
                    list = arrayList;
                }
                list.add(obj);
                if (split.length > 3) {
                    this.J.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            ue4.g(e, true);
        }
        Collections.sort(this.H, Comparator$CC.comparing(new w00((byte) 10)));
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
        ConnectionsManager.getInstance(rl6Var.getAccountInstance().a).sendRequest(new TLRPC.TL_help_getNearestDc(), new py3(this, hashMap, (byte) 22), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.F = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            nl6 nl6Var3 = this.b;
            nl6Var3.setSelection(nl6Var3.length());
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
        loadAnimation.setInterpolator(fv3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        tsb tsbVar = this.d;
        if ((!TextUtils.isEmpty(charSequence) || !TextUtils.isEmpty(text)) && !Objects.equals(text, charSequence)) {
            z = true;
        } else {
            z = false;
        }
        tsbVar.a(charSequence, z, false);
        hz7 hz7Var = this.e;
        if (charSequence != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        hz7Var.b(f, f, true);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == ds7.l4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = ds7.I2;
        if (i == i5) {
            rl6 rl6Var = this.h0;
            i3 = ((e) rl6Var).currentAccount;
            if (i2 == i3 && this.W) {
                this.W = false;
                i4 = ((e) rl6Var).currentAccount;
                ds7.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override
    public final void e() {
        this.N = false;
    }

    @Override
    public final void f() {
        int i;
        zb7 zb7Var = this.g0;
        if (zb7Var != null) {
            zb7Var.run();
            this.g0 = null;
        }
        this.a0 = true;
        if (this.W) {
            this.W = false;
            i = ((e) this.h0).currentAccount;
            ds7.f(i).n(this, ds7.I2);
        }
        CancellationTokenSource cancellationTokenSource = this.b0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.b0 = null;
        }
        pd pdVar = this.c0;
        if (pdVar != null) {
            pdVar.dismiss();
            this.c0 = null;
        }
        pd pdVar2 = this.d0;
        if (pdVar2 != null) {
            pdVar2.dismiss();
            this.d0 = null;
        }
    }

    @Override
    public String getHeaderName() {
        return of6.M0(2131742340, "YourPhone");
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
        TLRPC.TL_auth_sendCode tL_auth_sendCode;
        int i2;
        boolean z8;
        if (this.h0.getParentActivity() != null && !this.N && !this.h0.r0) {
            boolean z9 = d21.a;
            ue4.b("sim status = " + ((TelephonyManager) a.b.getSystemService("phone")).getSimState());
            if (this.a.length() != 0 && this.b.length() != 0) {
                String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                if (!this.O) {
                    Point point = ol.q;
                    if (point.x > point.y && !this.h0.s1() && this.h0.T.R() > ol.M(20.0f)) {
                        rl6 rl6Var = this.h0;
                        rl6Var.U = new fl6(this, (byte) 1);
                        ol.u1(rl6Var.fragmentView);
                        return;
                    }
                    rl6 rl6Var2 = this.h0;
                    Context context = this.h0.fragmentView.getContext();
                    rl6 rl6Var3 = this.h0;
                    rl6Var2.c0 = new el6(context, (ViewGroup) rl6Var3.fragmentView, rl6Var3.O, str2, new nz3(this, (byte) 16));
                    el6 el6Var = this.h0.c0;
                    el6Var.getClass();
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                    duration.addListener(new dl6(el6Var, (byte) 0));
                    duration.addUpdateListener(new al6(el6Var, (byte) 1));
                    duration.setInterpolator(j63.f);
                    duration.start();
                    return;
                }
                this.O = false;
                el6 el6Var2 = this.h0.c0;
                if (el6Var2 != null) {
                    int i3 = el6.G;
                    el6Var2.a();
                }
                boolean M1 = ol.M1();
                if (M1) {
                    if (this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (this.h0.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 28 && this.h0.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (i4 >= 26 && this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    rl6 rl6Var4 = this.h0;
                    z = M1;
                    if (rl6Var4.w) {
                        rl6Var4.r.clear();
                        if (!z3) {
                            this.h0.r.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z4) {
                            this.h0.r.add("android.permission.CALL_PHONE");
                        }
                        if (!z5) {
                            this.h0.r.add("android.permission.READ_CALL_LOG");
                        }
                        if (!z8 && i4 >= 26) {
                            this.h0.r.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.h0.r.isEmpty()) {
                            SharedPreferences e1 = yg7.e1();
                            if (!e1.getBoolean("firstlogin", true) && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                                try {
                                    this.h0.getParentActivity().requestPermissions((String[]) this.h0.r.toArray(new String[0]), 6);
                                    return;
                                } catch (Exception e) {
                                    ue4.g(e, true);
                                    return;
                                }
                            }
                            e1.edit().putBoolean("firstlogin", false).commit();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.h0.getParentActivity());
                            alertDialog$Builder.j(of6.M0(2131751728, "Continue"), null);
                            int i5 = 2131623958;
                            if (!z3 && (!z4 || !z5)) {
                                alertDialog$Builder.a.U = of6.M0(2131754259, "AllowReadCallAndLog");
                            } else if (z4 && z5) {
                                alertDialog$Builder.a.U = of6.M0(2131754260, "AllowReadCall");
                                i5 = 2131624067;
                            } else {
                                alertDialog$Builder.a.U = of6.M0(2131754258, "AllowReadCallLog");
                            }
                            int i6 = wtb.L5;
                            alertDialog$Builder.l(i5, 46, wtb.w0(null, i6, false), null);
                            alertDialog$Builder.m(i6, null);
                            rl6 rl6Var5 = this.h0;
                            rl6Var5.h = rl6Var5.showDialog(alertDialog$Builder.a);
                            this.O = true;
                            return;
                        }
                    }
                    z2 = true;
                } else {
                    z = M1;
                    z2 = true;
                    z3 = true;
                    z4 = true;
                    z5 = true;
                }
                if (this.F == z2) {
                    this.h0.z1(of6.M0(2131745785, null), of6.M0(2131752091, "ChooseCountry"));
                    this.h0.y1(false, z2);
                    return;
                }
                String str3 = "";
                String i7 = ec8.i("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
                rl6 rl6Var6 = this.h0;
                if (rl6Var6.G == 0 && (rl6Var6.getParentActivity() instanceof LaunchActivity)) {
                    for (int i8 = 0; i8 < 4; i8++) {
                        xgc h = xgc.h(i8);
                        if (h.o() && PhoneNumberUtils.compare(i7, h.f().phone)) {
                            boolean isTestBackend = ConnectionsManager.getInstance(i8).isTestBackend();
                            rl6 rl6Var7 = this.h0;
                            if (isTestBackend == rl6Var7.F) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rl6Var7.getParentActivity());
                                alertDialog$Builder2.a.S = of6.M0(2131689472, null);
                                alertDialog$Builder2.a.U = of6.M0(2131754704, "AccountAlreadyLoggedIn");
                                alertDialog$Builder2.j(of6.M0(2131754689, "AccountSwitch"), new dh(this, i8, (byte) 13));
                                alertDialog$Builder2.g(of6.M0(2131747545, "OK"), null);
                                this.h0.showDialog(alertDialog$Builder2.a);
                                this.h0.y1(false, true);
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
                if (this.h0.m0 || TextUtils.isEmpty(d21.f)) {
                    tL_codeSettings.allow_firebase = false;
                }
                ArrayList b = n50.b();
                if (b != null) {
                    for (int i9 = 0; i9 < b.size(); i9++) {
                        if (((TLRPC.TL_auth_authorization) b.get(i9)).future_auth_token != null) {
                            if (tL_codeSettings.logout_tokens == null) {
                                tL_codeSettings.logout_tokens = new ArrayList<>();
                            }
                            boolean z10 = d21.a;
                            ue4.b("login token to check ".concat(new String(((TLRPC.TL_auth_authorization) b.get(i9)).future_auth_token, StandardCharsets.UTF_8)));
                            tL_codeSettings.logout_tokens.add(((TLRPC.TL_auth_authorization) b.get(i9)).future_auth_token);
                            if (tL_codeSettings.logout_tokens.size() >= 20) {
                                break;
                            }
                        }
                    }
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
                int i10 = sharedPreferences.getInt("count", 0);
                if (i10 != 0) {
                    arrayList = new ArrayList();
                    int i11 = 0;
                    while (i11 < i10) {
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        SerializedData serializedData = new SerializedData(Utilities.v(sharedPreferences.getString("log_out_token_" + i11, str3)));
                        String str4 = str3;
                        TLRPC.TL_auth_loggedOut TLdeserialize = TLRPC.TL_auth_loggedOut.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                        if (TLdeserialize != null) {
                            arrayList.add(TLdeserialize);
                        }
                        i11++;
                        sharedPreferences = sharedPreferences2;
                        str3 = str4;
                    }
                }
                if (arrayList != null) {
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        ArrayList<byte[]> arrayList2 = tL_codeSettings.logout_tokens;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                            tL_codeSettings.logout_tokens = arrayList2;
                        }
                        arrayList2.add(((TLRPC.TL_auth_loggedOut) arrayList.get(i12)).future_auth_token);
                        if (tL_codeSettings.logout_tokens.size() >= 20) {
                            break;
                        }
                    }
                    SharedPreferences sharedPreferences3 = a.b.getSharedPreferences("saved_tokens", 0);
                    ArrayList arrayList3 = new ArrayList();
                    sharedPreferences3.edit().clear().apply();
                    System.currentTimeMillis();
                    for (int i13 = 0; i13 < Math.min(20, arrayList.size()); i13++) {
                        arrayList3.add((TLRPC.TL_auth_loggedOut) arrayList.get(i13));
                    }
                    if (arrayList3.size() > 0) {
                        SharedPreferences.Editor edit = sharedPreferences3.edit();
                        edit.putInt("count", arrayList3.size());
                        for (int i14 = 0; i14 < arrayList3.size(); i14++) {
                            SerializedData serializedData2 = new SerializedData(((TLRPC.TL_auth_loggedOut) arrayList3.get(i14)).getObjectSize());
                            ((TLRPC.TL_auth_loggedOut) arrayList3.get(i14)).serializeToStream(serializedData2);
                            edit.putString("log_out_token_" + i14, Utilities.f(serializedData2.toByteArray()));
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
                        HashSet r1 = this.h0.r1();
                        if (!r1.isEmpty()) {
                            tL_codeSettings.unknown_number = false;
                            tL_codeSettings.current_number = Collection.EL.stream(r1).anyMatch(new h36(i7, (byte) 1));
                        } else {
                            tL_codeSettings.unknown_number = true;
                            if (xgc.c() > 0) {
                                tL_codeSettings.allow_flashcall = false;
                            } else {
                                tL_codeSettings.current_number = false;
                            }
                        }
                    } catch (Exception e2) {
                        tL_codeSettings.unknown_number = true;
                        ue4.g(e2, true);
                    }
                }
                rl6 rl6Var8 = this.h0;
                if (rl6Var8.G != 2) {
                    i = ((e) rl6Var8).currentAccount;
                    ConnectionsManager.getInstance(i).cleanup(false);
                    TLRPC.TL_auth_sendCode tL_auth_sendCode2 = new TLRPC.TL_auth_sendCode();
                    tL_auth_sendCode2.api_hash = d21.e;
                    tL_auth_sendCode2.api_id = d21.d;
                    tL_auth_sendCode2.phone_number = i7;
                    tL_auth_sendCode2.settings = tL_codeSettings;
                    tL_auth_sendCode = tL_auth_sendCode2;
                } else {
                    TL_account.sendChangePhoneCode sendchangephonecode = new TL_account.sendChangePhoneCode();
                    sendchangephonecode.phone_number = i7;
                    sendchangephonecode.settings = tL_codeSettings;
                    tL_auth_sendCode = sendchangephonecode;
                }
                TLRPC.TL_auth_sendCode tL_auth_sendCode3 = tL_auth_sendCode;
                Bundle bundle = new Bundle();
                bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
                try {
                    bundle.putString("ephone", "+" + ec8.i(this.a.getText().toString(), false) + " " + ec8.i(this.b.getText().toString(), false));
                } catch (Exception e3) {
                    ue4.g(e3, true);
                    bundle.putString("ephone", "+" + i7);
                }
                bundle.putString("phoneFormated", i7);
                d03 d03Var = this.G;
                if (d03Var != null) {
                    bundle.putString("country", d03Var.c);
                }
                this.N = true;
                no3 no3Var = new no3((byte) 15, false);
                no3Var.c = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                no3Var.b = this.G;
                no3Var.d = (List) this.J.get(this.a.getText().toString());
                i2 = ((e) this.h0).currentAccount;
                this.h0.B1(ConnectionsManager.getInstance(i2).sendRequest(tL_auth_sendCode3, new fo0(this, bundle, i7, no3Var, tL_auth_sendCode3, (byte) 8), 27), true);
                return;
            }
            rl6.E1(this.f, false);
        }
    }

    @Override
    public final void j() {
        p();
        ii2 ii2Var = this.y;
        if (ii2Var != null) {
            ii2Var.c(this.h0.E, false);
        }
        ol.e3(new fl6(this, (byte) 0), rl6.A0);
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
        rl6 rl6Var = this.h0;
        Activity parentActivity = rl6Var.getParentActivity();
        if (!this.a0 && !this.N && rl6Var.a == 0 && parentActivity != null && !parentActivity.isFinishing()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.e().b(this, ds7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.e().n(this, ds7.l4);
    }

    @Override
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.K) {
            this.K = false;
            return;
        }
        this.L = true;
        this.a.setText(((d03) this.H.get(i)).c);
        this.L = false;
    }

    public final void p() {
        boolean z;
        boolean z2;
        boolean z3;
        d03 d03Var;
        if (!this.U && this.h0.G == 0) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                if (ol.M1()) {
                    if (this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 26 && this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    rl6 rl6Var = this.h0;
                    if (rl6Var.x && (!z || !z2)) {
                        rl6Var.s.clear();
                        if (!z) {
                            this.h0.s.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z2 && i >= 26) {
                            this.h0.s.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.h0.s.isEmpty()) {
                            new w96(this, new ArrayList(this.h0.s), (byte) 23).run();
                            return;
                        }
                        return;
                    }
                    this.U = true;
                    if (!rl6Var.y && z && z2) {
                        this.a.setAlpha(0.0f);
                        this.b.setAlpha(0.0f);
                        String i2 = ec8.i(telephonyManager.getLine1Number(), false);
                        if (!TextUtils.isEmpty(i2)) {
                            int i3 = 4;
                            String str = null;
                            if (i2.length() > 4) {
                                while (true) {
                                    if (i3 >= 1) {
                                        String substring = i2.substring(0, i3);
                                        List list = (List) this.I.get(substring);
                                        if (list == null) {
                                            d03Var = null;
                                        } else if (list.size() > 1) {
                                            String string = yg7.e1().getString("phone_code_last_matched_" + substring, null);
                                            d03Var = (d03) list.get(list.size() - 1);
                                            if (string != null) {
                                                ArrayList arrayList = this.H;
                                                int size = arrayList.size();
                                                int i4 = 0;
                                                while (true) {
                                                    if (i4 >= size) {
                                                        break;
                                                    }
                                                    Object obj = arrayList.get(i4);
                                                    i4++;
                                                    d03 d03Var2 = (d03) obj;
                                                    if (Objects.equals(d03Var2.d, string)) {
                                                        d03Var = d03Var2;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            d03Var = (d03) list.get(0);
                                        }
                                        if (d03Var != null) {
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
                                nl6 nl6Var = this.b;
                                nl6Var.setSelection(nl6Var.length());
                            }
                        }
                        if (this.b.length() > 0) {
                            AnimatorSet duration = new AnimatorSet().setDuration(300L);
                            nl6 nl6Var2 = this.a;
                            Property property = View.ALPHA;
                            duration.playTogether(ObjectAnimator.ofFloat(nl6Var2, property, 1.0f), ObjectAnimator.ofFloat(this.b, property, 1.0f));
                            duration.start();
                            this.O = true;
                            return;
                        }
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                    }
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    public final void q() {
        String str;
        int i;
        String str2 = this.S;
        nl6 nl6Var = this.b;
        if (nl6Var.getText() == null) {
            str = "";
        } else {
            str = nl6Var.getText().toString().replace(" ", "");
        }
        HashMap hashMap = this.J;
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
            if (this.T != i) {
                String str5 = (String) ((List) hashMap.get(str2)).get(i);
                int selectionStart = nl6Var.getSelectionStart();
                int selectionEnd = nl6Var.getSelectionEnd();
                if (str5 != null) {
                    str3 = str5.replace('X', '0');
                }
                nl6Var.setHintText(str3);
                nl6Var.setSelection(Math.max(0, Math.min(nl6Var.length(), selectionStart)), Math.max(0, Math.min(nl6Var.length(), selectionEnd)));
                this.T = i;
            }
        } else if (this.T != -1) {
            int selectionStart2 = nl6Var.getSelectionStart();
            int selectionEnd2 = nl6Var.getSelectionEnd();
            nl6Var.setHintText((String) null);
            nl6Var.setSelection(selectionStart2, selectionEnd2);
            this.T = -1;
        }
    }

    public final void r() {
        String country;
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (of6.D0().B != null) {
            country = of6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        this.h0.getConnectionsManager().sendRequest(tL_help_getCountriesList, new kl6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        rl6 rl6Var = this.h0;
        if (rl6Var.G == 0 && !this.V && !this.a0) {
            i = ((e) rl6Var).currentAccount;
            yg7 s1 = yg7.s1(i);
            if (!s1.D3) {
                if (!this.W) {
                    this.W = true;
                    i2 = ((e) rl6Var).currentAccount;
                    ds7.f(i2).a(this, ds7.I2);
                    i3 = ((e) rl6Var).currentAccount;
                    ConnectionsManager.getInstance(i3).updateDcSettings();
                    return;
                }
                return;
            }
            this.V = true;
            boolean z = d21.j;
            if (z && s1.E3) {
                wl3 wl3Var = new wl3(this, (byte) 25);
                if (!z) {
                    wl3Var.a(Collections.EMPTY_LIST);
                    return;
                }
                rl4 rl4Var = wl4.a;
                if (rl4Var == null) {
                    Object b = bl4.c().b(rl4.class);
                    b.getClass();
                    rl4Var = (rl4) b;
                    wl4.a = rl4Var;
                }
                pbd.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
                wbd wbdVar = new wbd(kn2.b(0, 1));
                kad kadVar = ((pbd) rl4Var).a;
                ji0 ji0Var = kad.l;
                Log.i(ji0Var.b, ji0Var.b("Requesting verification support info.", new Object[0]));
                spb b2 = tpb.b();
                b2.c = new ab4[]{gpd.a};
                b2.a = new dzb(wbdVar, (byte) 28);
                b2.d = (char) 37303;
                Task e = kadVar.e(0, b2.a());
                e.getClass();
                Task continueWithTask = e.continueWithTask(new Object());
                continueWithTask.getClass();
                continueWithTask.addOnSuccessListener(new pc((byte) 0), new sl4(wl3Var)).addOnFailureListener(new pc((byte) 0), new sl4(wl3Var));
                return;
            }
            t(false);
        }
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        zb7 zb7Var;
        rl6 rl6Var = this.h0;
        if (rl6Var.G == 0 && Build.VERSION.SDK_INT >= 28 && (z2 = d21.i) && !this.f0) {
            if (z || !this.e0) {
                this.f0 = true;
                this.e0 = true;
                final Context context = getContext();
                i = ((e) rl6Var).currentAccount;
                final jl6 jl6Var = new jl6(this, (byte) 0);
                if (!z2) {
                    zb7Var = null;
                } else {
                    context.getClass();
                    final f43 f43Var = new f43(context, (byte) 0);
                    final boolean[] zArr = new boolean[1];
                    TL_account.initPasskeyLogin initpasskeylogin = new TL_account.initPasskeyLogin();
                    initpasskeylogin.api_id = d21.d;
                    initpasskeylogin.api_hash = d21.e;
                    final Runnable[] runnableArr = {new vu2(i, ConnectionsManager.getInstance(i).sendRequestTyped(initpasskeylogin, new pc((byte) 0), new iic() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            o48.b(zArr, jl6Var, z, f43Var, context, i, runnableArr, (TL_account.passkeyLoginOptions) obj, (TLRPC.TL_error) obj2);
                        }
                    }, 8), (byte) 6)};
                    zb7Var = new zb7(zArr, runnableArr, (byte) 2);
                }
                this.g0 = zb7Var;
            }
        }
    }

    public final void u(String str, d03 d03Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = of6.E0(d03Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new c03((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) d03Var.a);
        setCountryButtonText(sx3.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.S = str;
        this.T = -1;
        q();
    }

    @Override
    public final void updateColors() {
        this.c.setTextColor(wtb.w0(null, wtb.G6, false));
        int w0 = wtb.w0(null, wtb.D6, false);
        ma6 ma6Var = this.n;
        ma6Var.setTextColor(w0);
        ma6Var.setLinkTextColor(wtb.w0(null, wtb.Xc, false));
        int i = 0;
        while (true) {
            tsb tsbVar = this.d;
            if (i >= tsbVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) tsbVar.getChildAt(i);
            textView.setTextColor(wtb.w0(null, wtb.G6, false));
            textView.setHintTextColor(wtb.w0(null, wtb.H6, false));
            i++;
        }
        int i2 = wtb.H6;
        int w02 = wtb.w0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        rl6.m1(imageView, w02, i3, mode);
        this.w = w02;
        int themedColor = this.h0.getThemedColor(wtb.i6);
        rl6.n1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = wtb.G6;
        this.h.setTextColor(wtb.w0(null, i4, false));
        int w03 = wtb.w0(null, i4, false);
        nl6 nl6Var = this.a;
        nl6Var.setTextColor(w03);
        int i5 = wtb.l6;
        nl6Var.setCursorColor(wtb.w0(null, i5, false));
        this.r.setBackgroundColor(wtb.w0(null, wtb.k6, false));
        int w04 = wtb.w0(null, i4, false);
        nl6 nl6Var2 = this.b;
        nl6Var2.setTextColor(w04);
        nl6Var2.setHintTextColor(wtb.w0(null, i2, false));
        nl6Var2.setCursorColor(wtb.w0(null, i5, false));
        ii2 ii2Var = this.y;
        if (ii2Var != null) {
            int i6 = wtb.Y6;
            int i7 = wtb.W6;
            int i8 = wtb.X6;
            CheckBoxSquare checkBoxSquare = ii2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            ii2Var.g();
        }
        ii2 ii2Var2 = this.E;
        if (ii2Var2 != null) {
            int i9 = wtb.Y6;
            int i10 = wtb.W6;
            int i11 = wtb.X6;
            CheckBoxSquare checkBoxSquare2 = ii2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            ii2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    @Override
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
