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
public final class ui6 extends ppa implements AdapterView.OnItemSelectedListener, ap7 {
    public final bh2 E;
    public byte F;
    public py2 G;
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
    public final ri6 a;
    public boolean a0;
    public final ri6 b;
    public CancellationTokenSource b0;
    public final TextView c;
    public hd c0;
    public final mpb d;
    public hd d0;
    public final hw7 e;
    public boolean e0;
    public final hw7 f;
    public boolean f0;
    public e97 g0;
    public final TextView h;
    public final vi6 h0;
    public final s76 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final bh2 y;

    public ui6(vi6 vi6Var, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        int i4;
        this.h0 = vi6Var;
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
        ks2.t(textView, 1, 18.0f);
        if (vi6Var.G == 2) {
            i = 2131752511;
        } else {
            i = 2131742429;
        }
        textView.setText(sc6.M0(i, null));
        textView.setGravity(17);
        textView.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(textView, que.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        textView.setOnClickListener(new vw5(this, context, (byte) 10));
        s76 s76Var = new s76(context, null);
        this.n = s76Var;
        if (vi6Var.G == 2) {
            i2 = 2131752512;
        } else {
            i2 = 2131744556;
        }
        s76Var.setText(sc6.M0(i2, null));
        s76Var.setTextSize(1, 14.0f);
        s76Var.setGravity(17);
        s76Var.setLineSpacing(gl.M(2.0f), 1.0f);
        addView(s76Var, que.t(-1, -2, 1, 32, 8, 32, 0));
        ?? viewSwitcher = new ViewSwitcher(context);
        this.d = viewSwitcher;
        viewSwitcher.setFactory(new zk3(context, (byte) 1));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, 2130772019);
        loadAnimation.setInterpolator(nt3.e);
        viewSwitcher.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(2131232197);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView((View) viewSwitcher, que.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, que.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        hw7 hw7Var = new hw7(context, null);
        this.e = hw7Var;
        hw7Var.setText(sc6.M0(2131751711, null));
        hw7Var.addView(linearLayout, que.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        hw7Var.setForceUseCenter(true);
        hw7Var.setFocusable(true);
        hw7Var.setContentDescription(sc6.M0(2131751711, null));
        hw7Var.setOnFocusChangeListener(new ts0(this, (byte) 13));
        addView(hw7Var, que.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        hw7Var.setOnClickListener(new View.OnClickListener(this) {
            public final ui6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                e31 e31Var;
                String str;
                int i5;
                int i6;
                byte b = r2;
                ui6 ui6Var = this.b;
                switch (b) {
                    case 0:
                        vi6 vi6Var2 = ui6Var.h0;
                        if (vi6Var2.getParentActivity() != null) {
                            boolean z = !vi6Var2.E;
                            vi6Var2.E = z;
                            ((bh2) view).c(z, true);
                            boolean z2 = vi6Var2.E;
                            f36 f36Var = vi6Var2.a0;
                            if (z2) {
                                e31Var = new e31(f36Var, null);
                                str = "SyncContactsOn";
                                i5 = 2131743935;
                                i6 = 2131623992;
                            } else {
                                e31Var = new e31(f36Var, null);
                                str = "SyncContactsOff";
                                i5 = 2131743936;
                                i6 = 2131623991;
                            }
                            ks2.v(str, i5, e31Var, i6, 36);
                            return;
                        }
                        return;
                    case 1:
                        vi6 vi6Var3 = ui6Var.h0;
                        if (vi6Var3.getParentActivity() != null) {
                            boolean z3 = !vi6Var3.F;
                            vi6Var3.F = z3;
                            ((bh2) view).c(z3, true);
                            if (vi6Var3.getConnectionsManager().isTestBackend() != vi6Var3.F) {
                                vi6Var3.getConnectionsManager().switchBackend(false);
                            }
                            ui6Var.r();
                            return;
                        }
                        return;
                    default:
                        ty2 ty2Var = new ty2(ui6Var.H, true);
                        ty2Var.r = new pi6(ui6Var);
                        ui6Var.h0.presentFragment(ty2Var);
                        return;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        hw7 hw7Var2 = new hw7(context, null);
        this.f = hw7Var2;
        hw7Var2.addView(linearLayout2, que.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        hw7Var2.setText(sc6.M0(2131747009, null));
        addView(hw7Var2, que.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, que.o(-2, -2));
        ri6 ri6Var = new ri6(this, context, (byte) 0);
        this.a = ri6Var;
        ri6Var.setInputType(3);
        ri6Var.setCursorSize(gl.M(20.0f));
        ri6Var.setCursorWidth(1.5f);
        ri6Var.setPadding(gl.M(10.0f), 0, 0, 0);
        ri6Var.setTextSize(1, 16.0f);
        ri6Var.setMaxLines(1);
        ri6Var.setGravity(19);
        ri6Var.setImeOptions(268435461);
        ri6Var.setBackground(null);
        ri6Var.setShowSoftInputOnFocus(gl.B1());
        ri6Var.setContentDescription(sc6.M0(2131748486, null));
        linearLayout2.addView(ri6Var, que.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        ri6Var.addTextChangedListener(new si6(this, (byte) 0));
        ri6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final ui6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                ui6 ui6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        ji6 ji6Var = ui6Var.h0.c0;
                        if (ji6Var != null) {
                            ji6Var.h.callOnClick();
                        } else {
                            ui6Var.h(null);
                        }
                        return true;
                    default:
                        ri6 ri6Var2 = ui6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        ri6Var2.requestFocus();
                        ri6Var2.setSelection(ri6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = que.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, gl.M(0.5f));
        linearLayout2.addView(view, k);
        ri6 ri6Var2 = new ri6(this, context, (byte) 1);
        this.b = ri6Var2;
        ri6Var2.setInputType(3);
        ri6Var2.setPadding(0, 0, 0, 0);
        ri6Var2.setCursorSize(gl.M(20.0f));
        ri6Var2.setCursorWidth(1.5f);
        ri6Var2.setTextSize(1, 16.0f);
        ri6Var2.setMaxLines(1);
        ri6Var2.setGravity(19);
        ri6Var2.setImeOptions(268435461);
        ri6Var2.setBackground(null);
        ri6Var2.setShowSoftInputOnFocus(gl.B1());
        ri6Var2.setContentDescription(sc6.M0(2131747009, null));
        linearLayout2.addView(ri6Var2, que.c(36.0f, -1));
        ri6Var2.addTextChangedListener(new ik2(this, (byte) 1));
        ri6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final ui6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView3, int i5, KeyEvent keyEvent) {
                byte b = r2;
                ui6 ui6Var = this.b;
                switch (b) {
                    case 0:
                        if (i5 != 5) {
                            return false;
                        }
                        ji6 ji6Var = ui6Var.h0.c0;
                        if (ji6Var != null) {
                            ji6Var.h.callOnClick();
                        } else {
                            ui6Var.h(null);
                        }
                        return true;
                    default:
                        ri6 ri6Var22 = ui6Var.b;
                        if (i5 != 5) {
                            return false;
                        }
                        ri6Var22.requestFocus();
                        ri6Var22.setSelection(ri6Var22.length());
                        return true;
                }
            }
        });
        int i5 = 56;
        if (vi6Var.y && vi6Var.G == 0) {
            bh2 bh2Var = new bh2(context, 2);
            this.y = bh2Var;
            bh2Var.e(sc6.M0(2131743943, "SyncContacts"), "", vi6Var.E, false, false);
            if (sc6.a0 && gl.N1()) {
                i4 = 56;
            } else {
                i4 = 0;
            }
            addView(bh2Var, que.t(-2, -1, 51, 16, 0, 16 + i4, 0));
            bh2Var.setOnClickListener(new View.OnClickListener(this) {
                public final ui6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    e31 e31Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    ui6 ui6Var = this.b;
                    switch (b) {
                        case 0:
                            vi6 vi6Var2 = ui6Var.h0;
                            if (vi6Var2.getParentActivity() != null) {
                                boolean z = !vi6Var2.E;
                                vi6Var2.E = z;
                                ((bh2) view2).c(z, true);
                                boolean z2 = vi6Var2.E;
                                f36 f36Var = vi6Var2.a0;
                                if (z2) {
                                    e31Var = new e31(f36Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743935;
                                    i6 = 2131623992;
                                } else {
                                    e31Var = new e31(f36Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743936;
                                    i6 = 2131623991;
                                }
                                ks2.v(str, i52, e31Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            vi6 vi6Var3 = ui6Var.h0;
                            if (vi6Var3.getParentActivity() != null) {
                                boolean z3 = !vi6Var3.F;
                                vi6Var3.F = z3;
                                ((bh2) view2).c(z3, true);
                                if (vi6Var3.getConnectionsManager().isTestBackend() != vi6Var3.F) {
                                    vi6Var3.getConnectionsManager().switchBackend(false);
                                }
                                ui6Var.r();
                                return;
                            }
                            return;
                        default:
                            ty2 ty2Var = new ty2(ui6Var.H, true);
                            ty2Var.r = new pi6(ui6Var);
                            ui6Var.h0.presentFragment(ty2Var);
                            return;
                    }
                }
            });
            i3 = 48;
        } else {
            i3 = 72;
        }
        boolean z = g11.a;
        if (vi6Var.G == 0) {
            bh2 bh2Var2 = new bh2(context, 2);
            this.E = bh2Var2;
            String M0 = sc6.M0(2131751563, null);
            boolean isTestBackend = vi6Var.getConnectionsManager().isTestBackend();
            vi6Var.F = isTestBackend;
            bh2Var2.e(M0, "", isTestBackend, false, false);
            addView(bh2Var2, que.t(-2, -1, 51, 16, 0, 16 + ((sc6.a0 && gl.N1()) ? i5 : 0), 0));
            i3 -= 24;
            bh2Var2.setOnClickListener(new View.OnClickListener(this) {
                public final ui6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    e31 e31Var;
                    String str;
                    int i52;
                    int i6;
                    byte b = r2;
                    ui6 ui6Var = this.b;
                    switch (b) {
                        case 0:
                            vi6 vi6Var2 = ui6Var.h0;
                            if (vi6Var2.getParentActivity() != null) {
                                boolean z2 = !vi6Var2.E;
                                vi6Var2.E = z2;
                                ((bh2) view2).c(z2, true);
                                boolean z22 = vi6Var2.E;
                                f36 f36Var = vi6Var2.a0;
                                if (z22) {
                                    e31Var = new e31(f36Var, null);
                                    str = "SyncContactsOn";
                                    i52 = 2131743935;
                                    i6 = 2131623992;
                                } else {
                                    e31Var = new e31(f36Var, null);
                                    str = "SyncContactsOff";
                                    i52 = 2131743936;
                                    i6 = 2131623991;
                                }
                                ks2.v(str, i52, e31Var, i6, 36);
                                return;
                            }
                            return;
                        case 1:
                            vi6 vi6Var3 = ui6Var.h0;
                            if (vi6Var3.getParentActivity() != null) {
                                boolean z3 = !vi6Var3.F;
                                vi6Var3.F = z3;
                                ((bh2) view2).c(z3, true);
                                if (vi6Var3.getConnectionsManager().isTestBackend() != vi6Var3.F) {
                                    vi6Var3.getConnectionsManager().switchBackend(false);
                                }
                                ui6Var.r();
                                return;
                            }
                            return;
                        default:
                            ty2 ty2Var = new ty2(ui6Var.H, true);
                            ty2Var.r = new pi6(ui6Var);
                            ui6Var.h0.presentFragment(ty2Var);
                            return;
                    }
                }
            });
        }
        if (i3 > 0 && !gl.N1()) {
            View space = new Space(context);
            space.setMinimumHeight(gl.M(i3));
            addView(space, que.o(-2, -2));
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
                    String i0 = sc6.i0(2131750473, obj.d);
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
            yc4.g(e, true);
        }
        Collections.sort(this.H, Comparator$CC.comparing(new xz((byte) 10)));
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
        ConnectionsManager.getInstance(vi6Var.getAccountInstance().a).sendRequest(new TLRPC.TL_help_getNearestDc(), new vw3(this, hashMap, (byte) 22), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.F = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            ri6 ri6Var3 = this.b;
            ri6Var3.setSelection(ri6Var3.length());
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
        loadAnimation.setInterpolator(nt3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        mpb mpbVar = this.d;
        if ((!TextUtils.isEmpty(charSequence) || !TextUtils.isEmpty(text)) && !Objects.equals(text, charSequence)) {
            z = true;
        } else {
            z = false;
        }
        mpbVar.a(charSequence, z, false);
        hw7 hw7Var = this.e;
        if (charSequence != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        hw7Var.b(f, f, true);
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void d() {
        this.N = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == ep7.l4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = ep7.J2;
        if (i == i5) {
            vi6 vi6Var = this.h0;
            i3 = ((e) vi6Var).currentAccount;
            if (i2 == i3 && this.W) {
                this.W = false;
                i4 = ((e) vi6Var).currentAccount;
                ep7.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override
    public final void e() {
        int i;
        e97 e97Var = this.g0;
        if (e97Var != null) {
            e97Var.run();
            this.g0 = null;
        }
        this.a0 = true;
        if (this.W) {
            this.W = false;
            i = ((e) this.h0).currentAccount;
            ep7.f(i).n(this, ep7.J2);
        }
        CancellationTokenSource cancellationTokenSource = this.b0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.b0 = null;
        }
        hd hdVar = this.c0;
        if (hdVar != null) {
            hdVar.dismiss();
            this.c0 = null;
        }
        hd hdVar2 = this.d0;
        if (hdVar2 != null) {
            hdVar2.dismiss();
            this.d0 = null;
        }
    }

    @Override
    public String getHeaderName() {
        return sc6.M0(2131742419, "YourPhone");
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
            boolean z9 = g11.a;
            yc4.b("sim status = " + ((TelephonyManager) a.b.getSystemService("phone")).getSimState());
            if (this.a.length() != 0 && this.b.length() != 0) {
                String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                if (!this.O) {
                    Point point = gl.q;
                    if (point.x > point.y && !this.h0.r1() && this.h0.T.Q() > gl.M(20.0f)) {
                        vi6 vi6Var = this.h0;
                        vi6Var.U = new ki6(this, (byte) 1);
                        gl.u1(vi6Var.fragmentView);
                        return;
                    }
                    vi6 vi6Var2 = this.h0;
                    Context context = this.h0.fragmentView.getContext();
                    vi6 vi6Var3 = this.h0;
                    vi6Var2.c0 = new ji6(context, (ViewGroup) vi6Var3.fragmentView, vi6Var3.O, str2, new e44(this, (byte) 12));
                    ji6 ji6Var = this.h0.c0;
                    ji6Var.getClass();
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                    duration.addListener(new ii6(ji6Var, (byte) 0));
                    duration.addUpdateListener(new fi6(ji6Var, (byte) 1));
                    duration.setInterpolator(t43.f);
                    duration.start();
                    return;
                }
                this.O = false;
                ji6 ji6Var2 = this.h0.c0;
                if (ji6Var2 != null) {
                    int i3 = ji6.G;
                    ji6Var2.a();
                }
                boolean M1 = gl.M1();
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
                    vi6 vi6Var4 = this.h0;
                    z = M1;
                    if (vi6Var4.w) {
                        vi6Var4.r.clear();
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
                            SharedPreferences e1 = ce7.e1();
                            if (!e1.getBoolean("firstlogin", true) && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                                try {
                                    this.h0.getParentActivity().requestPermissions((String[]) this.h0.r.toArray(new String[0]), 6);
                                    return;
                                } catch (Exception e) {
                                    yc4.g(e, true);
                                    return;
                                }
                            }
                            e1.edit().putBoolean("firstlogin", false).commit();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.h0.getParentActivity());
                            alertDialog$Builder.j(sc6.M0(2131751728, "Continue"), null);
                            int i5 = 2131623958;
                            if (!z3 && (!z4 || !z5)) {
                                alertDialog$Builder.a.U = sc6.M0(2131754259, "AllowReadCallAndLog");
                            } else if (z4 && z5) {
                                alertDialog$Builder.a.U = sc6.M0(2131754260, "AllowReadCall");
                                i5 = 2131624067;
                            } else {
                                alertDialog$Builder.a.U = sc6.M0(2131754258, "AllowReadCallLog");
                            }
                            int i6 = pqb.L5;
                            alertDialog$Builder.l(i5, 46, pqb.w0(null, i6, false), null);
                            alertDialog$Builder.m(i6, null);
                            vi6 vi6Var5 = this.h0;
                            vi6Var5.h = vi6Var5.showDialog(alertDialog$Builder.a);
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
                    this.h0.y1(sc6.M0(2131745790, null), sc6.M0(2131752091, "ChooseCountry"));
                    this.h0.x1(false, z2);
                    return;
                }
                String str3 = "";
                String h = d98.h("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
                vi6 vi6Var6 = this.h0;
                if (vi6Var6.G == 0 && (vi6Var6.getParentActivity() instanceof LaunchActivity)) {
                    for (int i7 = 0; i7 < 4; i7++) {
                        pdc h2 = pdc.h(i7);
                        if (h2.o() && PhoneNumberUtils.compare(h, h2.f().phone)) {
                            boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                            vi6 vi6Var7 = this.h0;
                            if (isTestBackend == vi6Var7.F) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vi6Var7.getParentActivity());
                                alertDialog$Builder2.a.S = sc6.M0(2131689472, null);
                                alertDialog$Builder2.a.U = sc6.M0(2131754704, "AccountAlreadyLoggedIn");
                                alertDialog$Builder2.j(sc6.M0(2131754689, "AccountSwitch"), new vg(this, i7, (byte) 13));
                                alertDialog$Builder2.g(sc6.M0(2131747550, "OK"), null);
                                this.h0.showDialog(alertDialog$Builder2.a);
                                this.h0.x1(false, true);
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
                if (this.h0.m0 || TextUtils.isEmpty(g11.f)) {
                    tL_codeSettings.allow_firebase = false;
                }
                ArrayList b = q40.b();
                if (b != null) {
                    for (int i8 = 0; i8 < b.size(); i8++) {
                        if (((TLRPC.TL_auth_authorization) b.get(i8)).future_auth_token != null) {
                            if (tL_codeSettings.logout_tokens == null) {
                                tL_codeSettings.logout_tokens = new ArrayList<>();
                            }
                            boolean z10 = g11.a;
                            yc4.b("login token to check ".concat(new String(((TLRPC.TL_auth_authorization) b.get(i8)).future_auth_token, StandardCharsets.UTF_8)));
                            tL_codeSettings.logout_tokens.add(((TLRPC.TL_auth_authorization) b.get(i8)).future_auth_token);
                            if (tL_codeSettings.logout_tokens.size() >= 20) {
                                break;
                            }
                        }
                    }
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
                int i9 = sharedPreferences.getInt("count", 0);
                if (i9 != 0) {
                    arrayList = new ArrayList();
                    int i10 = 0;
                    while (i10 < i9) {
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        SerializedData serializedData = new SerializedData(Utilities.v(sharedPreferences.getString("log_out_token_" + i10, str3)));
                        String str4 = str3;
                        TLRPC.TL_auth_loggedOut TLdeserialize = TLRPC.TL_auth_loggedOut.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                        if (TLdeserialize != null) {
                            arrayList.add(TLdeserialize);
                        }
                        i10++;
                        sharedPreferences = sharedPreferences2;
                        str3 = str4;
                    }
                }
                if (arrayList != null) {
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        ArrayList<byte[]> arrayList2 = tL_codeSettings.logout_tokens;
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                            tL_codeSettings.logout_tokens = arrayList2;
                        }
                        arrayList2.add(((TLRPC.TL_auth_loggedOut) arrayList.get(i11)).future_auth_token);
                        if (tL_codeSettings.logout_tokens.size() >= 20) {
                            break;
                        }
                    }
                    SharedPreferences sharedPreferences3 = a.b.getSharedPreferences("saved_tokens", 0);
                    ArrayList arrayList3 = new ArrayList();
                    sharedPreferences3.edit().clear().apply();
                    System.currentTimeMillis();
                    for (int i12 = 0; i12 < Math.min(20, arrayList.size()); i12++) {
                        arrayList3.add((TLRPC.TL_auth_loggedOut) arrayList.get(i12));
                    }
                    if (arrayList3.size() > 0) {
                        SharedPreferences.Editor edit = sharedPreferences3.edit();
                        edit.putInt("count", arrayList3.size());
                        for (int i13 = 0; i13 < arrayList3.size(); i13++) {
                            SerializedData serializedData2 = new SerializedData(((TLRPC.TL_auth_loggedOut) arrayList3.get(i13)).getObjectSize());
                            ((TLRPC.TL_auth_loggedOut) arrayList3.get(i13)).serializeToStream(serializedData2);
                            edit.putString("log_out_token_" + i13, Utilities.f(serializedData2.toByteArray()));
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
                        HashSet q1 = this.h0.q1();
                        if (!q1.isEmpty()) {
                            tL_codeSettings.unknown_number = false;
                            tL_codeSettings.current_number = Collection.EL.stream(q1).anyMatch(new n06(h, (byte) 1));
                        } else {
                            tL_codeSettings.unknown_number = true;
                            if (pdc.c() > 0) {
                                tL_codeSettings.allow_flashcall = false;
                            } else {
                                tL_codeSettings.current_number = false;
                            }
                        }
                    } catch (Exception e2) {
                        tL_codeSettings.unknown_number = true;
                        yc4.g(e2, true);
                    }
                }
                vi6 vi6Var8 = this.h0;
                if (vi6Var8.G != 2) {
                    i = ((e) vi6Var8).currentAccount;
                    ConnectionsManager.getInstance(i).cleanup(false);
                    TLRPC.TL_auth_sendCode tL_auth_sendCode2 = new TLRPC.TL_auth_sendCode();
                    tL_auth_sendCode2.api_hash = g11.e;
                    tL_auth_sendCode2.api_id = g11.d;
                    tL_auth_sendCode2.phone_number = h;
                    tL_auth_sendCode2.settings = tL_codeSettings;
                    tL_auth_sendCode = tL_auth_sendCode2;
                } else {
                    TL_account.sendChangePhoneCode sendchangephonecode = new TL_account.sendChangePhoneCode();
                    sendchangephonecode.phone_number = h;
                    sendchangephonecode.settings = tL_codeSettings;
                    tL_auth_sendCode = sendchangephonecode;
                }
                TLRPC.TL_auth_sendCode tL_auth_sendCode3 = tL_auth_sendCode;
                Bundle bundle = new Bundle();
                bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
                try {
                    bundle.putString("ephone", "+" + d98.h(this.a.getText().toString(), false) + " " + d98.h(this.b.getText().toString(), false));
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    bundle.putString("ephone", "+" + h);
                }
                bundle.putString("phoneFormated", h);
                py2 py2Var = this.G;
                if (py2Var != null) {
                    bundle.putString("country", py2Var.c);
                }
                this.N = true;
                zm3 zm3Var = new zm3((byte) 14, false);
                zm3Var.c = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
                zm3Var.b = this.G;
                zm3Var.d = (List) this.J.get(this.a.getText().toString());
                i2 = ((e) this.h0).currentAccount;
                this.h0.A1(ConnectionsManager.getInstance(i2).sendRequest(tL_auth_sendCode3, new in0(this, bundle, h, zm3Var, tL_auth_sendCode3, (byte) 8), 27), true);
                return;
            }
            vi6.D1(this.f, false);
        }
    }

    @Override
    public final void j() {
        p();
        bh2 bh2Var = this.y;
        if (bh2Var != null) {
            bh2Var.c(this.h0.E, false);
        }
        gl.e3(new ki6(this, (byte) 0), vi6.A0);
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
        vi6 vi6Var = this.h0;
        Activity parentActivity = vi6Var.getParentActivity();
        if (!this.a0 && !this.N && vi6Var.a == 0 && parentActivity != null && !parentActivity.isFinishing()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.e().b(this, ep7.l4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.l4);
    }

    @Override
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.K) {
            this.K = false;
            return;
        }
        this.L = true;
        this.a.setText(((py2) this.H.get(i)).c);
        this.L = false;
    }

    public final void p() {
        boolean z;
        boolean z2;
        boolean z3;
        py2 py2Var;
        if (!this.U && this.h0.G == 0) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
                if (gl.M1()) {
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
                    vi6 vi6Var = this.h0;
                    if (vi6Var.x && (!z || !z2)) {
                        vi6Var.s.clear();
                        if (!z) {
                            this.h0.s.add("android.permission.READ_PHONE_STATE");
                        }
                        if (!z2 && i >= 26) {
                            this.h0.s.add("android.permission.READ_PHONE_NUMBERS");
                        }
                        if (!this.h0.s.isEmpty()) {
                            new c76(this, new ArrayList(this.h0.s), (byte) 23).run();
                            return;
                        }
                        return;
                    }
                    this.U = true;
                    if (!vi6Var.y && z && z2) {
                        this.a.setAlpha(0.0f);
                        this.b.setAlpha(0.0f);
                        String h = d98.h(telephonyManager.getLine1Number(), false);
                        if (!TextUtils.isEmpty(h)) {
                            int i2 = 4;
                            String str = null;
                            if (h.length() > 4) {
                                while (true) {
                                    if (i2 >= 1) {
                                        String substring = h.substring(0, i2);
                                        List list = (List) this.I.get(substring);
                                        if (list == null) {
                                            py2Var = null;
                                        } else if (list.size() > 1) {
                                            String string = ce7.e1().getString("phone_code_last_matched_" + substring, null);
                                            py2Var = (py2) list.get(list.size() - 1);
                                            if (string != null) {
                                                ArrayList arrayList = this.H;
                                                int size = arrayList.size();
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 >= size) {
                                                        break;
                                                    }
                                                    Object obj = arrayList.get(i3);
                                                    i3++;
                                                    py2 py2Var2 = (py2) obj;
                                                    if (Objects.equals(py2Var2.d, string)) {
                                                        py2Var = py2Var2;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            py2Var = (py2) list.get(0);
                                        }
                                        if (py2Var != null) {
                                            str = h.substring(i2);
                                            this.a.setText(substring);
                                            z3 = true;
                                            break;
                                        }
                                        i2--;
                                    } else {
                                        z3 = false;
                                        break;
                                    }
                                }
                                if (!z3) {
                                    str = h.substring(1);
                                    this.a.setText(h.substring(0, 1));
                                }
                            }
                            if (str != null) {
                                this.b.requestFocus();
                                this.b.setText(str);
                                ri6 ri6Var = this.b;
                                ri6Var.setSelection(ri6Var.length());
                            }
                        }
                        if (this.b.length() > 0) {
                            AnimatorSet duration = new AnimatorSet().setDuration(300L);
                            ri6 ri6Var2 = this.a;
                            Property property = View.ALPHA;
                            duration.playTogether(ObjectAnimator.ofFloat(ri6Var2, property, 1.0f), ObjectAnimator.ofFloat(this.b, property, 1.0f));
                            duration.start();
                            this.O = true;
                            return;
                        }
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                    }
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    public final void q() {
        String str;
        int i;
        String str2 = this.S;
        ri6 ri6Var = this.b;
        if (ri6Var.getText() == null) {
            str = "";
        } else {
            str = ri6Var.getText().toString().replace(" ", "");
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
                int selectionStart = ri6Var.getSelectionStart();
                int selectionEnd = ri6Var.getSelectionEnd();
                if (str5 != null) {
                    str3 = str5.replace('X', '0');
                }
                ri6Var.setHintText(str3);
                ri6Var.setSelection(Math.max(0, Math.min(ri6Var.length(), selectionStart)), Math.max(0, Math.min(ri6Var.length(), selectionEnd)));
                this.T = i;
            }
        } else if (this.T != -1) {
            int selectionStart2 = ri6Var.getSelectionStart();
            int selectionEnd2 = ri6Var.getSelectionEnd();
            ri6Var.setHintText((String) null);
            ri6Var.setSelection(selectionStart2, selectionEnd2);
            this.T = -1;
        }
    }

    public final void r() {
        String country;
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (sc6.D0().B != null) {
            country = sc6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        this.h0.getConnectionsManager().sendRequest(tL_help_getCountriesList, new oi6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        vi6 vi6Var = this.h0;
        if (vi6Var.G == 0 && !this.V && !this.a0) {
            i = ((e) vi6Var).currentAccount;
            ce7 s1 = ce7.s1(i);
            if (!s1.D3) {
                if (!this.W) {
                    this.W = true;
                    i2 = ((e) vi6Var).currentAccount;
                    ep7.f(i2).a(this, ep7.J2);
                    i3 = ((e) vi6Var).currentAccount;
                    ConnectionsManager.getInstance(i3).updateDcSettings();
                    return;
                }
                return;
            }
            this.V = true;
            boolean z = g11.j;
            if (z && s1.E3) {
                ik3 ik3Var = new ik3(this, (byte) 25);
                if (!z) {
                    ik3Var.a(Collections.EMPTY_LIST);
                    return;
                }
                wj4 wj4Var = ak4.a;
                if (wj4Var == null) {
                    Object b = gj4.c().b(wj4.class);
                    b.getClass();
                    wj4Var = (wj4) b;
                    ak4.a = wj4Var;
                }
                v7d.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
                c8d c8dVar = new c8d(cm2.b(0, 1));
                q6d q6dVar = ((v7d) wj4Var).a;
                mh0 mh0Var = q6d.l;
                Log.i(mh0Var.b, mh0Var.b("Requesting verification support info.", new Object[0]));
                lmb b2 = mmb.b();
                b2.c = new j94[]{hld.a};
                b2.a = new lvb(c8dVar, (byte) 29);
                b2.d = (char) 37303;
                Task e = q6dVar.e(0, b2.a());
                e.getClass();
                Task continueWithTask = e.continueWithTask(new Object());
                continueWithTask.getClass();
                continueWithTask.addOnSuccessListener(new hc((byte) 0), new xj4(ik3Var)).addOnFailureListener(new hc((byte) 0), new xj4(ik3Var));
                return;
            }
            t(false);
        }
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        e97 e97Var;
        vi6 vi6Var = this.h0;
        if (vi6Var.G == 0 && Build.VERSION.SDK_INT >= 28 && (z2 = g11.i) && !this.f0) {
            if (z || !this.e0) {
                this.f0 = true;
                this.e0 = true;
                final Context context = getContext();
                i = ((e) vi6Var).currentAccount;
                final ni6 ni6Var = new ni6(this, (byte) 0);
                if (!z2) {
                    e97Var = null;
                } else {
                    context.getClass();
                    final vj0 vj0Var = new vj0(context, (byte) 1);
                    final boolean[] zArr = new boolean[1];
                    TL_account.initPasskeyLogin initpasskeylogin = new TL_account.initPasskeyLogin();
                    initpasskeylogin.api_id = g11.d;
                    initpasskeylogin.api_hash = g11.e;
                    final Runnable[] runnableArr = {new it2(i, ConnectionsManager.getInstance(i).sendRequestTyped(initpasskeylogin, new hc((byte) 0), new zec() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            o18.b(zArr, ni6Var, z, vj0Var, context, i, runnableArr, (TL_account.passkeyLoginOptions) obj, (TLRPC.TL_error) obj2);
                        }
                    }, 8), (byte) 6)};
                    e97Var = new e97(zArr, runnableArr, (byte) 2);
                }
                this.g0 = e97Var;
            }
        }
    }

    public final void u(String str, py2 py2Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = sc6.E0(py2Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new oy2((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) py2Var.a);
        setCountryButtonText(yv3.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.S = str;
        this.T = -1;
        q();
    }

    @Override
    public final void updateColors() {
        this.c.setTextColor(pqb.w0(null, pqb.G6, false));
        int w0 = pqb.w0(null, pqb.D6, false);
        s76 s76Var = this.n;
        s76Var.setTextColor(w0);
        s76Var.setLinkTextColor(pqb.w0(null, pqb.Xc, false));
        int i = 0;
        while (true) {
            mpb mpbVar = this.d;
            if (i >= mpbVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) mpbVar.getChildAt(i);
            textView.setTextColor(pqb.w0(null, pqb.G6, false));
            textView.setHintTextColor(pqb.w0(null, pqb.H6, false));
            i++;
        }
        int i2 = pqb.H6;
        int w02 = pqb.w0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        vi6.l1(imageView, w02, i3, mode);
        this.w = w02;
        int themedColor = this.h0.getThemedColor(pqb.i6);
        vi6.m1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = pqb.G6;
        this.h.setTextColor(pqb.w0(null, i4, false));
        int w03 = pqb.w0(null, i4, false);
        ri6 ri6Var = this.a;
        ri6Var.setTextColor(w03);
        int i5 = pqb.l6;
        ri6Var.setCursorColor(pqb.w0(null, i5, false));
        this.r.setBackgroundColor(pqb.w0(null, pqb.k6, false));
        int w04 = pqb.w0(null, i4, false);
        ri6 ri6Var2 = this.b;
        ri6Var2.setTextColor(w04);
        ri6Var2.setHintTextColor(pqb.w0(null, i2, false));
        ri6Var2.setCursorColor(pqb.w0(null, i5, false));
        bh2 bh2Var = this.y;
        if (bh2Var != null) {
            int i6 = pqb.Y6;
            int i7 = pqb.W6;
            int i8 = pqb.X6;
            CheckBoxSquare checkBoxSquare = bh2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            bh2Var.g();
        }
        bh2 bh2Var2 = this.E;
        if (bh2Var2 != null) {
            int i9 = pqb.Y6;
            int i10 = pqb.W6;
            int i11 = pqb.X6;
            CheckBoxSquare checkBoxSquare2 = bh2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            bh2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    @Override
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
