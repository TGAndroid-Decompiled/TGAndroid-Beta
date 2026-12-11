package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public abstract class ck {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static ce A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder V2 = am.V2(jh6.M0(2131746962, null));
        ce ceVar = alertDialog$Builder.a;
        ceVar.U = V2;
        int i = jwb.L5;
        alertDialog$Builder.l(2131624123, 72, jwb.x0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(jh6.M0(2131746958, null), new hf(activity, (byte) 0));
        alertDialog$Builder.g(jh6.M0(2131751731, null), null);
        return ceVar;
    }

    public static ce B(Activity activity, boolean z, TLRPC.User user, sk7 sk7Var, ewb ewbVar) {
        int i;
        int i2;
        int x0;
        boolean z2;
        int[] iArr = new int[1];
        String[] strArr = {jh6.M0(2131745267, null), jh6.M0(2131745266, null), jh6.M0(2131745265, null), jh6.M0(2131745264, null)};
        LinearLayout l = ku2.l(activity, 1);
        l.setPadding(0, 0, 0, am.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(jh6.M0(2131748571, null));
        } else if (user != null) {
            textView.setText(jh6.a0(null, null, 2131748568, rjc.k(user, true)));
        } else {
            textView.setText(jh6.M0(2131748569, null));
        }
        hxb.X(textView, jwb.j5, ewbVar);
        textView.setTextSize(1, 16.0f);
        int i3 = 3;
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (jh6.a0) {
            i3 = 5;
        }
        int i4 = i3 | 48;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        l.addView(textView, b1f.t(-2, -2, i4, 24, i2, 24, 8));
        for (int i5 = 0; i5 < 4; i5++) {
            ha9 ha9Var = new ha9(activity, ewbVar);
            ha9Var.d = (byte) 42;
            ha9Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
            ha9Var.setTag(Integer.valueOf(i5));
            a(ha9Var, jwb.g7, jwb.E5, ewbVar);
            String str = strArr[i5];
            if (iArr[0] == i5) {
                z2 = true;
            } else {
                z2 = false;
            }
            ha9Var.b(str, z2);
            l.addView(ha9Var);
            ha9Var.setOnClickListener(new gg(iArr, l));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, activity);
        ce ceVar = alertDialog$Builder.a;
        if (z) {
            ceVar.S = jh6.M0(2131748570, null);
        } else {
            int i6 = jwb.L5;
            if (ewbVar != null) {
                x0 = ewbVar.g(i6);
            } else {
                x0 = jwb.x0(null, i6, false);
            }
            ceVar.c0 = new kma(activity, 0);
            ceVar.d0 = x0;
            ceVar.e0 = -1;
            if (ewbVar == null) {
                alertDialog$Builder.m(i6, null);
            }
        }
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(jh6.M0(2131745109, null), new o(iArr, sk7Var, (byte) 7));
        alertDialog$Builder.h(jh6.M0(2131752564, null), null);
        return ceVar;
    }

    public static vy0 C(final long j, final long j2, final ewb ewbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        vy0 i = zr8.i(eVar.getParentActivity(), false, 1, ewbVar);
        i.O = jh6.M0(2131747582, null);
        i.P = true;
        CharSequence[] charSequenceArr = {jh6.a0("MuteFor", null, 2131748039, jh6.G(1, "Hours", new Object[0])), jh6.a0("MuteFor", null, 2131748039, jh6.G(8, "Hours", new Object[0])), jh6.a0("MuteFor", null, 2131748039, jh6.G(2, "Days", new Object[0])), jh6.M0(2131748040, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3;
                if (i2 == 0) {
                    i3 = 0;
                } else {
                    int i4 = 1;
                    if (i2 != 1) {
                        i4 = 2;
                        if (i2 != 2) {
                            i4 = 3;
                        }
                    }
                    i3 = i4;
                }
                pw7.n(djc.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (m41.a(eVar2)) {
                    m41.z(eVar2, i3, 0, ewbVar).j();
                }
            }
        };
        i.L = charSequenceArr;
        i.K = onClickListener;
        return i;
    }

    public static void D(Context context, ewb ewbVar, ak akVar) {
        int x0;
        int x02;
        int x03;
        int x04;
        int x05;
        if (context == null) {
            return;
        }
        int i = jwb.j5;
        if (ewbVar != null) {
            x0 = ewbVar.g(i);
            x02 = ewbVar.g(jwb.h5);
            ewbVar.g(jwb.yj);
            ewbVar.g(jwb.Cj);
            ewbVar.g(jwb.E8);
            ewbVar.g(jwb.G8);
            ewbVar.g(jwb.i6);
            x03 = ewbVar.g(jwb.Hi);
            x04 = ewbVar.g(jwb.Di);
            x05 = ewbVar.g(jwb.Fi);
        } else {
            x0 = jwb.x0(null, i, false);
            x02 = jwb.x0(null, jwb.h5, false);
            jwb.x0(null, jwb.yj, false);
            jwb.x0(null, jwb.Cj, false);
            jwb.x0(null, jwb.E8, false);
            jwb.x0(null, jwb.G8, false);
            jwb.x0(null, jwb.i6, false);
            x03 = jwb.x0(null, jwb.Hi, false);
            x04 = jwb.x0(null, jwb.Di, false);
            x05 = jwb.x0(null, jwb.Fi, false);
        }
        int i2 = x04;
        int i3 = x05;
        xhd xhdVar = new xhd(context, ewbVar);
        ((vy0) xhdVar.a).u0 = false;
        int[] iArr = {30, 60, 120, 180, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        pj pjVar = new pj(context, ewbVar, iArr);
        pjVar.setMinValue(0);
        pjVar.setMaxValue(20);
        pjVar.setTextColor(x0);
        pjVar.setValue(0);
        pjVar.setFormatter(new ih(iArr, (byte) 1));
        kj kjVar = new kj(context, pjVar, (byte) 1);
        kjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        kjVar.addView(frameLayout, b1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131748037, null));
        textView.setTextColor(x0);
        ku2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        kjVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        zb zbVar = new zb(context, (byte) 6);
        linearLayout.addView(pjVar, b1f.l(1.0f, 0, 270));
        pjVar.setOnValueChangedListener(new ug((byte) 18));
        zbVar.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        zbVar.setGravity(17);
        zbVar.setTextColor(x03);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setTypeface(am.o());
        int M = am.M(8.0f);
        zbVar.setBackgroundDrawable(jwb.i0(M, M, M, M, i2, i3, i3));
        zbVar.setText(jh6.M0(2131753852, null));
        kjVar.addView(zbVar, b1f.t(-1, 48, 83, 16, 15, 16, 16));
        zbVar.setOnClickListener(new vg(iArr, pjVar, akVar, xhdVar, (byte) 2));
        vy0 vy0Var = (vy0) xhdVar.a;
        vy0Var.N = kjVar;
        vy0Var.show();
        vy0Var.o0(x02);
        vy0Var.G(x02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = str;
        HashMap hashMap = new HashMap();
        int i = jwb.L5;
        hashMap.put("info1", Integer.valueOf(jwb.x0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(jwb.x0(null, i, false)));
        alertDialog$Builder.l(2131624111, 52, jwb.x0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        ceVar.X = true;
        alertDialog$Builder.j(jh6.M0(2131752000, null), null);
        ceVar.U = str2;
        return alertDialog$Builder;
    }

    public static ce F(Activity activity, long j, final long j2, int i, final Runnable runnable, ewb ewbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        boolean z;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = li7.s1(djc.t0).Z3;
        final int[] iArr = new int[1];
        if (j3 != 0) {
            i3 = 0;
            int i5 = sharedPreferences.getInt("priority_" + j3, 3);
            iArr[0] = i5;
            if (i5 == 3) {
                iArr[0] = 0;
            } else if (i5 == 4) {
                iArr[0] = 1;
            } else if (i5 == 5) {
                iArr[0] = 2;
            } else if (i5 == 0) {
                iArr[0] = 3;
            } else {
                iArr[0] = 4;
            }
            charSequenceArr = new String[]{jh6.M0(2131747538, null), jh6.M0(2131747540, null), jh6.M0(2131747539, null), jh6.M0(2131747541, null), jh6.M0(2131747537, null)};
            i2 = 1;
        } else {
            i2 = 1;
            i3 = 0;
            if (i4 == 1) {
                iArr[0] = sharedPreferences.getInt("priority_messages", 1);
            } else if (i4 == 0) {
                iArr[0] = sharedPreferences.getInt("priority_group", 1);
            } else if (i4 == 2) {
                iArr[0] = sharedPreferences.getInt("priority_channel", 1);
            } else if (i4 == 3) {
                iArr[0] = sharedPreferences.getInt("priority_stories", 1);
            } else if (i4 == 4 || i4 == 5) {
                iArr[0] = sharedPreferences.getInt("priority_react", 1);
            }
            int i6 = iArr[0];
            if (i6 == 4) {
                iArr[0] = 0;
            } else if (i6 == 5) {
                iArr[0] = 1;
            } else {
                c = 2;
                if (i6 == 0) {
                    iArr[0] = 2;
                } else {
                    iArr[0] = 3;
                }
                CharSequence[] charSequenceArr2 = new String[4];
                charSequenceArr2[0] = jh6.M0(2131747540, null);
                charSequenceArr2[1] = jh6.M0(2131747539, null);
                charSequenceArr2[c] = jh6.M0(2131747541, null);
                charSequenceArr2[3] = jh6.M0(2131747537, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = jh6.M0(2131747540, null);
            charSequenceArr22[1] = jh6.M0(2131747539, null);
            charSequenceArr22[c] = jh6.M0(2131747541, null);
            charSequenceArr22[3] = jh6.M0(2131747537, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout l = ku2.l(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, ewbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            ha9 ha9Var = new ha9(activity, ewbVar);
            ha9Var.setPadding(am.M(4.0f), i7, am.M(4.0f), i7);
            ha9Var.setTag(Integer.valueOf(i8));
            a(ha9Var, jwb.g7, jwb.E5, ewbVar);
            CharSequence charSequence = charSequenceArr[i8];
            if (iArr[i7] == i8) {
                z = 1;
            } else {
                z = i7;
            }
            ha9Var.b(charSequence, z);
            l.addView(ha9Var);
            ha9Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int i9;
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i10 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = li7.s1(djc.t0).Z3.edit();
                    long j4 = j3;
                    if (j4 != 0) {
                        int i11 = iArr2[0];
                        if (i11 == 0) {
                            i10 = 3;
                        } else if (i11 == 1) {
                            i10 = 4;
                        } else if (i11 == 2) {
                            i10 = 5;
                        } else if (i11 != 3) {
                            i10 = 1;
                        }
                        edit.putInt("priority_" + j4, i10);
                        pw7.n(djc.t0).f(j4, j2);
                    } else {
                        int i12 = iArr2[0];
                        if (i12 == 0) {
                            i9 = 4;
                        } else if (i12 == 1) {
                            i9 = 5;
                        } else if (i12 == 2) {
                            i9 = 0;
                        } else {
                            i9 = 1;
                        }
                        int i13 = i4;
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        if (i13 == 1) {
                            edit.putInt("priority_messages", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_messages", 1);
                        } else if (i13 == 0) {
                            edit.putInt("priority_group", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_group", 1);
                        } else if (i13 == 2) {
                            edit.putInt("priority_channel", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_channel", 1);
                        } else if (i13 == 3) {
                            edit.putInt("priority_stories", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_stories", 1);
                        } else if (i13 == 4 || i13 == 5) {
                            edit.putInt("priority_react", i9);
                            iArr2[0] = sharedPreferences2.getInt("priority_react", 1);
                        }
                        pw7.n(djc.t0).g(i13);
                    }
                    edit.commit();
                    alertDialog$Builder.a.J0.run();
                    runnable.run();
                }
            });
            i8++;
            j3 = j;
            i4 = i;
            i7 = i7;
        }
        String M0 = jh6.M0(2131747564, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(jh6.M0(2131752564, null), null);
        return ceVar;
    }

    public static void G(int i, long j, e83 e83Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            gh ghVar = new gh(i, j, e83Var, context, photo);
            vy0 vy0Var = new vy0(1, (ewb) e83Var, context, true);
            vy0Var.F();
            vy0Var.O = jh6.M0(2131745868, null);
            vy0Var.P = true;
            hh hhVar = new hh(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, e83Var, ghVar, (byte) 0);
            vy0Var.L = new CharSequence[]{jh6.M0(2131745877, null), jh6.M0(2131745883, null), jh6.M0(2131745876, null), jh6.M0(2131745885, null), jh6.M0(2131745882, null), jh6.M0(2131745880, null), jh6.M0(2131745879, null), jh6.M0(2131745881, null)};
            vy0Var.M = new int[]{2131232105, 2131232345, 2131232348, 2131232078, 2131232344, 2131232347, 2131232349, 2131232346};
            vy0Var.K = hhVar;
            vy0Var.show();
        }
    }

    public static xhd H(final Context context, final long j, long j2, int i, boolean z, final ak akVar, Runnable runnable, zj zjVar, ewb ewbVar) {
        int i2;
        ViewGroup viewGroup;
        Context context2;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        boolean[] zArr;
        ox7 ox7Var;
        long j3;
        int i3;
        t7 t7Var;
        boolean[] zArr2;
        int[] iArr;
        String[] strArr;
        TextView textView;
        Calendar calendar;
        boolean[] zArr3;
        int i4;
        int i5;
        ViewGroup viewGroup2;
        String[] strArr2;
        int[] iArr2;
        t7 t7Var2;
        TextView textView2;
        TextView textView3;
        bf7 bf7Var;
        vy0 vy0Var;
        final t7 t7Var3;
        int i6;
        View view;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        int i7;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = djc.h(djc.t0).e();
        final xhd xhdVar = new xhd(context, ewbVar);
        ((vy0) xhdVar.a).u0 = false;
        ox7 ox7Var2 = new ox7(context, ewbVar);
        int i8 = zjVar.a;
        int i9 = zjVar.c;
        int i10 = zjVar.b;
        ox7Var2.setTextColor(i8);
        ox7Var2.setTextOffset(am.M(10.0f));
        ox7Var2.setItemCount(5);
        final ?? ox7Var3 = new ox7(context, ewbVar);
        ox7Var3.setWrapSelectorWheel(true);
        ox7Var3.setAllItemsCount(24);
        ox7Var3.setItemCount(5);
        ox7Var3.setTextColor(i8);
        ox7Var3.setTextOffset(-am.M(10.0f));
        final ?? ox7Var4 = new ox7(context, ewbVar);
        ox7Var4.setWrapSelectorWheel(true);
        ox7Var4.setAllItemsCount(60);
        ox7Var4.setItemCount(5);
        ox7Var4.setTextColor(i8);
        ox7Var4.setTextOffset(-am.M(34.0f));
        ?? frameLayout3 = new FrameLayout(context);
        ?? tiVar = new ti(context, ox7Var2, ox7Var3, ox7Var4, (byte) 1);
        tiVar.setClipToPadding(false);
        tiVar.setClipChildren(false);
        tiVar.setOrientation(1);
        frameLayout3.addView(tiVar, b1f.c(-1.0f, -1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout3.addView(frameLayout4, b1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        FrameLayout frameLayout5 = new FrameLayout(context);
        tiVar.addView(frameLayout5, b1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView4 = new TextView(context);
        if (j == e) {
            i2 = 0;
            textView4.setText(jh6.M0(2131745164, null));
        } else {
            i2 = 0;
            textView4.setText(jh6.M0(2131745515, null));
        }
        textView4.setTextColor(i8);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(am.o());
        frameLayout5.addView(textView4, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView4.setOnTouchListener(new r8((byte) 12));
        boolean[] zArr4 = new boolean[1];
        zArr4[i2] = true;
        if (!fi3.D(j) || j == e || (X1 = li7.s1(djc.t0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            viewGroup = tiVar;
            context2 = context;
            frameLayout = frameLayout5;
            frameLayout2 = frameLayout4;
            zArr = zArr4;
            ox7Var = ox7Var2;
            j3 = e;
            i3 = -1;
            t7Var = null;
        } else {
            String k = rjc.k(X1, true);
            if (k.length() > 10) {
                i7 = i2;
                k = k.substring(i7, 10).concat("…");
            } else {
                i7 = i2;
            }
            String str = k;
            frameLayout2 = frameLayout4;
            zArr = zArr4;
            viewGroup = tiVar;
            ox7Var = ox7Var2;
            j3 = e;
            i3 = -1;
            t7 t7Var4 = new t7(context, null, 0, zjVar.a, false, ewbVar);
            context2 = context;
            t7Var4.setLongClickEnabled(i7);
            t7Var4.setSubMenuOpenSide(2);
            t7Var4.setIcon(2131231250);
            t7Var4.setBackground(jwb.f0(i9, 1, -1));
            frameLayout = frameLayout5;
            frameLayout.addView(t7Var4, b1f.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var4.g(1, jh6.a0(null, null, 2131745506, str));
            t7Var4.setContentDescription(jh6.M0(2131754834, null));
            t7Var = t7Var4;
        }
        if (t7Var != null) {
            t7Var.setOnClickListener(new t(t7Var, zjVar, (byte) 13));
            zArr2 = zArr;
            t7Var.setDelegate(new bf(akVar, zArr2, xhdVar, (byte) 0));
        } else {
            zArr2 = zArr;
        }
        ?? imageView = new ImageView(context2);
        final z99 z99Var = new z99(2131624112, am.M(24.0f), am.M(24.0f), true, null);
        z99Var.F(true);
        z99Var.h = true;
        z99Var.start();
        z99Var.I(40);
        z99Var.L(40);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(z99Var);
        imageView.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(jwb.f0(i9, 1, i3));
        frameLayout.addView(imageView, b1f.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        ?? linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ViewGroup viewGroup3 = viewGroup;
        viewGroup3.addView((View) linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        final zb zbVar = new zb(context2, (byte) 1);
        linearLayout.addView(ox7Var, b1f.l(0.5f, 0, 270));
        ox7Var.setMinValue(0);
        ox7Var.setMaxValue(365);
        ox7Var.setWrapSelectorWheel(false);
        ox7Var.setFormatter(new e((byte) 18));
        final ox7 ox7Var5 = ox7Var;
        final long j4 = j3;
        mx7 mx7Var = new mx7() {
            @Override
            public final void i(ox7 ox7Var6, int i11) {
                int i12;
                if (j4 == j) {
                    i12 = 1;
                } else {
                    i12 = 0;
                }
                ck.g(zb.this, null, 0L, 0L, i12, ox7Var5, ox7Var3, ox7Var4);
            }
        };
        ox7Var5.setOnValueChangedListener(mx7Var);
        ox7Var3.setMinValue(0);
        ox7Var3.setMaxValue(23);
        linearLayout.addView(ox7Var3, b1f.l(0.2f, 0, 270));
        ox7Var3.setFormatter(new e((byte) 20));
        ox7Var3.setOnValueChangedListener(mx7Var);
        ox7Var4.setMinValue(0);
        ox7Var4.setMaxValue(59);
        ox7Var4.setValue(0);
        ox7Var4.setFormatter(new e((byte) 21));
        linearLayout.addView(ox7Var4, b1f.l(0.3f, 0, 270));
        ox7Var4.setOnValueChangedListener(mx7Var);
        if (j2 > 0 && j2 != 2147483646) {
            long j5 = 1000 * j2;
            calendar2.setTimeInMillis(System.currentTimeMillis());
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            calendar2.set(11, 0);
            int timeInMillis = (int) ((j5 - calendar2.getTimeInMillis()) / 86400000);
            calendar2.setTimeInMillis(j5);
            if (timeInMillis >= 0) {
                ox7Var4.setValue(calendar2.get(12));
                ox7Var3.setValue(calendar2.get(11));
                ox7Var5 = ox7Var5;
                ox7Var5.setValue(timeInMillis);
            } else {
                ox7Var5 = ox7Var5;
            }
        }
        final boolean[] zArr5 = {true};
        g(zbVar, null, 0L, 0L, j4 == j ? 1 : 0, ox7Var5, ox7Var3, ox7Var4);
        if (ConnectionsManager.getInstance(djc.t0).isTestBackend()) {
            iArr = new int[]{0, 60, 300, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            strArr = new String[]{jh6.M0(2131748227, null), "Every minute", "Every 5 minutes", jh6.M0(2131748229, null), jh6.M0(2131748226, null), jh6.M0(2131748230, null), jh6.M0(2131748228, null), jh6.M0(2131748232, null), jh6.M0(2131748231, null), jh6.M0(2131748225, null)};
            textView = null;
        } else {
            iArr = new int[]{0, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            textView = null;
            strArr = new String[]{jh6.M0(2131748227, null), jh6.M0(2131748229, null), jh6.M0(2131748226, null), jh6.M0(2131748230, null), jh6.M0(2131748228, null), jh6.M0(2131748232, null), jh6.M0(2131748231, null), jh6.M0(2131748225, null)};
        }
        if (z) {
            calendar = calendar2;
            zArr3 = zArr2;
            i4 = i10;
            i5 = 0;
            viewGroup2 = viewGroup3;
            strArr2 = strArr;
            iArr2 = iArr;
            t7Var2 = t7Var;
            textView2 = textView;
            textView3 = textView2;
            bf7Var = textView3;
        } else {
            ?? frameLayout6 = new FrameLayout(context2);
            int v = jwb.v(i10, jwb.r1(0.075f, i8));
            String[] strArr3 = strArr;
            int r1 = jwb.r1(0.1f, i8);
            zArr3 = zArr2;
            textView3 = new TextView(context2);
            int[] iArr4 = iArr;
            calendar = calendar2;
            textView3.setTextSize(1, 13.0f);
            textView3.setTextColor(i8);
            i5 = 0;
            textView3.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
            int M = am.M(14.0f);
            int v2 = jwb.v(v, r1);
            textView3.setBackground(jwb.i0(M, M, M, M, v, v2, v2));
            textView3.setGravity(17);
            i4 = i10;
            strArr2 = strArr3;
            bf7 bf7Var2 = new bf7(iArr4, iArr3, strArr2, textView3, (byte) 6);
            iArr2 = iArr4;
            bf7Var2.run();
            frameLayout6.addView(textView3, b1f.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ViewGroup viewGroup4 = viewGroup3;
            viewGroup4.addView((View) frameLayout6, b1f.o(-1, -2));
            t7Var2 = t7Var;
            bf7Var = bf7Var2;
            textView2 = frameLayout6;
            viewGroup2 = viewGroup4;
        }
        zbVar.setPadding(am.M(34.0f), i5, am.M(34.0f), i5);
        zbVar.setGravity(17);
        zbVar.setTextColor(zjVar.g);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setTypeface(am.o());
        int i11 = zjVar.h;
        float[] fArr = new float[1];
        fArr[i5] = 24.0f;
        zbVar.setBackground(awb.e(i11, fArr));
        viewGroup2.addView(zbVar, b1f.t(-1, 48, 83, 16, 15, 16, 16));
        int i12 = i4;
        final Calendar calendar3 = calendar;
        final boolean[] zArr6 = zArr3;
        zbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i13;
                zArr5[0] = false;
                if (j4 == j) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
                ox7 ox7Var6 = ox7Var5;
                wi wiVar = ox7Var3;
                xi xiVar = ox7Var4;
                boolean g = ck.g(null, null, 0L, 0L, i13, ox7Var6, wiVar, xiVar);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, ox7Var6.getValue());
                calendar4.set(11, wiVar.getValue());
                calendar4.set(12, xiVar.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                boolean z2 = zArr6[0];
                akVar.s((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], z2);
                ((vy0) xhdVar.a).w0.run();
            }
        });
        vy0 vy0Var2 = (vy0) xhdVar.a;
        vy0Var2.N = frameLayout3;
        vy0Var2.show();
        vy0Var2.setOnDismissListener(new pg(runnable, zArr5));
        vy0Var2.o0(i12);
        vy0Var2.G(i12);
        if (textView3 != null) {
            String[] strArr4 = strArr2;
            t7Var3 = t7Var2;
            i6 = 1;
            view = imageView;
            vy0Var = vy0Var2;
            textView3.setOnClickListener(new rh(frameLayout2, ewbVar, vy0Var, (FrameLayout) textView2, iArr2, strArr4, iArr3, (bf7) bf7Var));
        } else {
            vy0Var = vy0Var2;
            t7Var3 = t7Var2;
            i6 = 1;
            view = imageView;
        }
        final xl5[] xl5VarArr = new xl5[i6];
        final vy0 vy0Var3 = vy0Var;
        final boolean[] zArr7 = zArr3;
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i13;
                String M0;
                int i14;
                int i15;
                int i16;
                int i17;
                boolean[] zArr8 = zArr7;
                boolean z2 = zArr8[0];
                zArr8[0] = !z2;
                z99 z99Var2 = z99Var;
                int i18 = z99Var2.b0;
                if (!z2) {
                    if (i18 >= 40) {
                        z99Var2.I(0);
                    }
                    z99Var2.L(40);
                    z99Var2.start();
                } else {
                    if (i18 < 40) {
                        z99Var2.I(40);
                    }
                    z99Var2.L(80);
                    z99Var2.start();
                }
                xl5[] xl5VarArr2 = xl5VarArr;
                xl5 xl5Var = xl5VarArr2[0];
                if (xl5Var != null) {
                    xl5Var.f(true);
                    xl5VarArr2[0] = null;
                }
                li7 s1 = li7.s1(djc.t0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = li7.s1(djc.t0).M0(Long.valueOf(-j6));
                xl5 xl5Var2 = new xl5(context, 3);
                xl5VarArr2[0] = xl5Var2;
                xl5Var2.s();
                xl5Var2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
                xl5Var2.r(20.0f);
                xl5Var2.t(am.M(12.0f), am.M(4.0f), jwb.r1(0.25f, -16777216));
                if (ve2.V(M02)) {
                    if (zArr8[0]) {
                        i17 = 2131745510;
                    } else {
                        i17 = 2131745514;
                    }
                    M0 = jh6.M0(i17, null);
                } else if (M02 == null && X12 != null) {
                    if (j6 == j4) {
                        if (zArr8[0]) {
                            i15 = 2131745507;
                        } else {
                            i15 = 2131745511;
                        }
                        M0 = jh6.M0(i15, null);
                    } else {
                        if (zArr8[0]) {
                            i14 = 2131745509;
                        } else {
                            i14 = 2131745513;
                        }
                        M0 = jh6.a0(null, null, i14, rjc.l(X12));
                    }
                } else {
                    if (zArr8[0]) {
                        i13 = 2131745508;
                    } else {
                        i13 = 2131745512;
                    }
                    M0 = jh6.M0(i13, null);
                }
                xl5Var2.u(M0);
                xl5Var2.d = 5000L;
                if (t7Var3 != null) {
                    i16 = 42;
                } else {
                    i16 = -8;
                }
                xl5Var2.o(1.0f, -(i16 + 20));
                xl5Var2.r0 = new nh(xl5Var2, (byte) 0);
                vy0 vy0Var4 = vy0Var3;
                vy0Var4.b.setClipToPadding(false);
                vy0Var4.b.setClipChildren(false);
                vy0Var4.b.addView(xl5Var2, b1f.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                xl5Var2.w();
            }
        });
        return xhdVar;
    }

    public static xhd I(Context context, long j, ak akVar, ewb ewbVar) {
        return H(context, j, -1L, 0, false, akVar, null, new zj(ewbVar), ewbVar);
    }

    public static void J(Context context, long j, ak akVar) {
        H(context, j, -1L, 0, false, akVar, null, new zj(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, ewb ewbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        if (str == null) {
            str = jh6.M0(2131689472, null);
        }
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = str;
        ceVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(jh6.M0(2131747489, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(str3, new ne(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static ce M(Context context, ewb ewbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = str;
        ceVar.U = charSequence;
        alertDialog$Builder.j(str2, new ne(runnable, (byte) 4));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        return ceVar;
    }

    public static o8 N(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, View view, float f, float f2) {
        if (view != null) {
            o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
            o8Var.e = true;
            o8Var.c = (short) 220;
            o8Var.setOutsideTouchable(true);
            o8Var.setClippingEnabled(true);
            o8Var.setAnimationStyle(2131755192);
            o8Var.setFocusable(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), Integer.MIN_VALUE));
            o8Var.setInputMethodMode(2);
            o8Var.getContentView().setFocusableInTouchMode(true);
            float f3 = 0.0f;
            View view2 = view;
            float f4 = 0.0f;
            while (view2 != view.getRootView()) {
                f3 += view2.getX();
                f4 += view2.getY();
                view2 = (View) view2.getParent();
                if (view2 == null) {
                    break;
                }
            }
            o8Var.showAtLocation(view.getRootView(), 0, (int) ((f3 + f) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() / 2.0f)), (int) ((f4 + f2) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() / 2.0f)));
            o8Var.b();
            return o8Var;
        }
        return null;
    }

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, ewb ewbVar, xk7 xk7Var) {
        View view;
        ewb b1 = jwb.b1(ewbVar);
        Activity X = am.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        ce[] ceVarArr = new ce[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b1, context);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = str;
        ceVar.U = str2;
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i2 = jwb.j5;
        hxb.X(editTextBoldCursor, i2, b1);
        hxb.D(editTextBoldCursor, jwb.Mi, b1);
        editTextBoldCursor.setHint(str3);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setInputType(147457);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setPadding(am.M(16.0f), am.M(11.0f), am.M(16.0f), am.M(11.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(jwb.q6, b1);
        if (str4 != null) {
            editTextBoldCursor.setText(str4);
        }
        editTextBoldCursor.setOnEditorActionListener(new uf(editTextBoldCursor, i, xk7Var, ceVarArr, view, (byte) 0));
        editTextBoldCursor.addTextChangedListener(new zi(i, editTextBoldCursor));
        ShapeDrawable b0 = jwb.b0(am.M(22.0f), jwb.r1(0.06f, jwb.w0(i2, b1)));
        dxb K = hxb.K(0.06f, i2);
        editTextBoldCursor.setBackground(b0);
        hxb.j(editTextBoldCursor, b0, K, null, b1);
        LinearLayout j = gp9.j(context, 1);
        j.addView((View) editTextBoldCursor, b1f.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        ceVar.a = Math.min(am.M(320.0f), (am.q.x * 85) / 100);
        alertDialog$Builder.j(str5, new vf((Object) editTextBoldCursor, i, xk7Var, (byte) 0));
        alertDialog$Builder.g(jh6.M0(2131752564, null), new e((byte) 19));
        ceVarArr[0] = ceVar;
        if (eVar != null) {
            am.X2(X, eVar.getClassGuid());
        }
        ce ceVar2 = ceVarArr[0];
        ceVar2.k0 = false;
        ceVar2.setOnDismissListener(new wf(editTextBoldCursor, eVar, X, (byte) 0));
        ceVarArr[0].setOnShowListener(new xf(editTextBoldCursor, (byte) 0));
        ceVarArr[0].show();
        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
    }

    public static void P(Context context, e eVar, ewb ewbVar, xk7 xk7Var) {
        O(context, eVar, jh6.M0(2131744375, null), jh6.M0(2131744382, null), jh6.M0(2131744356, null), null, 12, jh6.M0(2131751712, null), ewbVar, xk7Var);
    }

    public static xhd Q(Context context, long j, final ak akVar, ewb ewbVar, int i) {
        int i2;
        final int i3;
        int i4;
        int i5;
        int i6;
        int x0 = jwb.x0(null, jwb.j5, false);
        int x02 = jwb.x0(null, jwb.h5, false);
        jwb.x0(null, jwb.yj, false);
        jwb.x0(null, jwb.Cj, false);
        jwb.x0(null, jwb.E8, false);
        jwb.x0(null, jwb.G8, false);
        int i7 = jwb.i6;
        jwb.x0(null, i7, false);
        int x03 = jwb.x0(null, jwb.Hi, false);
        int x04 = jwb.x0(null, jwb.Di, false);
        jwb.x0(null, jwb.Fi, false);
        if (context == null) {
            return null;
        }
        final xhd xhdVar = new xhd(context, ewbVar);
        ((vy0) xhdVar.a).u0 = false;
        final ox7 ox7Var = new ox7(context, ewbVar);
        ox7Var.setTextColor(x0);
        ox7Var.setTextOffset(am.M(10.0f));
        ox7Var.setItemCount(5);
        final ?? ox7Var2 = new ox7(context, ewbVar);
        ox7Var2.setWrapSelectorWheel(true);
        ox7Var2.setAllItemsCount(24);
        ox7Var2.setItemCount(5);
        ox7Var2.setTextColor(x0);
        ox7Var2.setTextOffset(-am.M(10.0f));
        final ?? ox7Var3 = new ox7(context, ewbVar);
        ox7Var3.setWrapSelectorWheel(true);
        ox7Var3.setAllItemsCount(60);
        ox7Var3.setItemCount(5);
        ox7Var3.setTextColor(x0);
        ox7Var3.setTextOffset(-am.M(34.0f));
        ti tiVar = new ti(context, ox7Var, ox7Var2, ox7Var3, (byte) 7);
        tiVar.setOrientation(1);
        LinearLayout j2 = gp9.j(context, 1);
        tiVar.addView(j2, b1f.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131743946;
        } else {
            i2 = 2131746753;
        }
        textView.setText(jh6.M0(i2, null));
        textView.setTextColor(x0);
        ku2.s(textView, 1, 20.0f);
        j2.addView(textView, b1f.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new r8((byte) 2));
        TextView textView2 = new TextView(context);
        hxb.X(textView2, jwb.z6, ewbVar);
        ku2.q(14.0f, 1, 2131746752, textView2, null);
        j2.addView(textView2, b1f.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new r8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        tiVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i8 = calendar.get(1);
        su2 su2Var = li7.s1(djc.t0).n4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = su2Var.g(timeUnit) << 1;
        final long g2 = li7.s1(djc.t0).n4.j.g(timeUnit) - 86400;
        final zb zbVar = new zb(context, (byte) 8);
        linearLayout.addView(ox7Var, b1f.l(0.5f, 0, 270));
        ox7Var.setMinValue(0);
        ox7Var.setMaxValue(365);
        ox7Var.setWrapSelectorWheel(false);
        ox7Var.setFormatter(new se(i8, (byte) 1));
        if (i == 1) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        mx7 mx7Var = new mx7() {
            @Override
            public final void i(ox7 ox7Var4, int i9) {
                ck.g(zb.this, null, g, g2, i3, ox7Var, ox7Var2, ox7Var3);
            }
        };
        ox7Var.setOnValueChangedListener(mx7Var);
        ox7Var2.setMinValue(0);
        ox7Var2.setMaxValue(23);
        linearLayout.addView((View) ox7Var2, b1f.l(0.2f, 0, 270));
        ox7Var2.setFormatter(new e((byte) 23));
        ox7Var2.setOnValueChangedListener(mx7Var);
        ox7Var3.setMinValue(0);
        ox7Var3.setMaxValue(59);
        ox7Var3.setValue(0);
        ox7Var3.setFormatter(new e((byte) 24));
        linearLayout.addView((View) ox7Var3, b1f.l(0.3f, 0, 270));
        ox7Var3.setOnValueChangedListener(mx7Var);
        if (j > 0 && j != 2147483646) {
            long j3 = 1000 * j;
            i4 = x02;
            i5 = i7;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j3 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j3);
            if (timeInMillis >= 0) {
                ox7Var3.setValue(calendar.get(12));
                ox7Var2.setValue(calendar.get(11));
                ox7Var.setValue(timeInMillis);
            }
        } else {
            i4 = x02;
            i5 = i7;
        }
        final boolean[] zArr = {true};
        g(zbVar, null, g, g2, i3, ox7Var, ox7Var2, ox7Var3);
        zbVar.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        zbVar.setGravity(17);
        zbVar.setTextColor(x03);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setTypeface(am.o());
        zbVar.setBackground(awb.e(x04, 8.0f));
        tiVar.addView(zbVar, b1f.t(-1, 48, 83, 16, 15, 16, 4));
        final int i9 = i3;
        zbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i9;
                ox7 ox7Var4 = ox7Var;
                uj ujVar = ox7Var2;
                vj vjVar = ox7Var3;
                boolean g3 = ck.g(null, null, j4, j5, b, ox7Var4, ujVar, vjVar);
                long epochMilli = LocalDate.now().plusDays(ox7Var4.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, ujVar.getValue());
                calendar2.set(12, vjVar.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                akVar.s((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((vy0) xhdVar.a).w0.run();
            }
        });
        n7f.b(zbVar, 0.02f, 1.2f);
        zb zbVar2 = new zb(context, (byte) 9);
        zbVar2.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        zbVar2.setGravity(17);
        if (i == 1) {
            i6 = 2131748198;
        } else {
            i6 = 2131746750;
        }
        zbVar2.setText(jh6.M0(i6, null));
        zbVar2.setTextColor(x04);
        zbVar2.setTextSize(1, 14.0f);
        int M = am.M(8.0f);
        int i10 = jwb.d6;
        int x05 = jwb.x0(null, i10, false);
        int x06 = jwb.x0(null, i5, false);
        pg0 i0 = jwb.i0(M, M, M, M, x05, x06, x06);
        dxb M2 = hxb.M(i10);
        dxb M3 = hxb.M(i5);
        zbVar2.setBackground(i0);
        hxb.j(zbVar2, i0, M2, M3, null);
        tiVar.addView(zbVar2, b1f.t(-1, 48, 83, 16, 0, 16, 16));
        zbVar2.setOnClickListener(new c0(zArr, akVar, xhdVar, (byte) 3));
        n7f.b(zbVar2, 0.02f, 1.2f);
        vy0 vy0Var = (vy0) xhdVar.a;
        vy0Var.N = tiVar;
        vy0Var.show();
        vy0Var.setOnDismissListener(new h5(zArr));
        vy0Var.o0(i4);
        vy0Var.G(i4);
        return xhdVar;
    }

    public static ce R(e eVar, ewb ewbVar) {
        URLSpan[] uRLSpanArr;
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        hc6 hc6Var = new hc6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(jh6.M0(2131753970, null).replace("\n", "<br>")));
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new oj(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        hc6Var.setText(spannableString);
        hc6Var.setTextSize(1, 16.0f);
        hxb.G(hc6Var, jwb.k5, ewbVar);
        hxb.C(hc6Var, jwb.l5, ewbVar);
        hc6Var.setPadding(am.M(23.0f), 0, am.M(23.0f), 0);
        hc6Var.setMovementMethod(new wl((byte) 0));
        hxb.X(hc6Var, jwb.j5, ewbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, eVar.getParentActivity());
        alertDialog$Builder.n(hc6Var);
        String M0 = jh6.M0(2131753971, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        alertDialog$Builder.j(jh6.M0(2131753969, null), new i6(eVar, (byte) 2));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        return ceVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, ewb ewbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        alertDialog$Builder.a.S = jh6.M0(2131748314, null);
        ox7 ox7Var = new ox7(context, null);
        ox7Var.setMinValue(0);
        ox7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            ox7Var.setValue(i);
        } else if (i == 30) {
            ox7Var.setValue(16);
        } else if (i == 60) {
            ox7Var.setValue(17);
        } else if (i == 3600) {
            ox7Var.setValue(18);
        } else if (i == 86400) {
            ox7Var.setValue(19);
        } else if (i == 604800) {
            ox7Var.setValue(20);
        } else if (i == 0) {
            ox7Var.setValue(0);
        }
        ox7Var.setFormatter(new ug((byte) 8));
        alertDialog$Builder.n(ox7Var);
        alertDialog$Builder.g(jh6.M0(2131751313, null), new o(encryptedChat, ox7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, iwb iwbVar, hwb hwbVar) {
        hwb hwbVar2;
        int i2;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        String str2 = null;
        editTextBoldCursor.setBackground(null);
        hxb.F(editTextBoldCursor, jwb.u5, jwb.v5, jwb.q7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = jh6.M0(2131747985, null);
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(jh6.M0(2131751712, null), new sma((byte) 1));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(am.V2(jh6.M0(2131751073, null)));
        } else {
            textView.setText(jh6.M0(2131751074, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(am.M(23.0f), am.M(12.0f), am.M(23.0f), am.M(6.0f));
        int i3 = jwb.j5;
        hxb.X(textView, i3, null);
        linearLayout.addView(textView, b1f.o(-1, -2));
        editTextBoldCursor.setTextSize(1, 16.0f);
        hxb.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.B(jwb.G6, null);
        editTextBoldCursor.setCursorSize(am.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, am.M(4.0f), 0, 0);
        linearLayout.addView((View) editTextBoldCursor, b1f.t(-1, 36, 51, 24, 6, 24, 0));
        editTextBoldCursor.setOnEditorActionListener(new fi((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        j10.r(9306112, hashMap, "Berry", 14598550, "Brandy");
        j10.r(8391495, hashMap, "Cherry", 16744272, "Coral");
        j10.r(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        j10.r(14725375, hashMap, "Mauve", 16761035, "Pink");
        j10.r(16711680, hashMap, "Red", 16711807, "Rose");
        j10.r(8406555, hashMap, "Russet", 16720896, "Scarlet");
        j10.r(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        j10.r(16760576, hashMap, "Amber", 15438707, "Apricot");
        j10.r(16508850, hashMap, "Banana", 10601738, "Citrus");
        j10.r(11560192, hashMap, "Ginger", 16766720, "Gold");
        j10.r(16640272, hashMap, "Lemon", 16753920, "Orange");
        j10.r(16770484, hashMap, "Peach", 16739155, "Persimmon");
        j10.r(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        j10.r(16763004, hashMap, "Topaz", 16776960, "Yellow");
        j10.r(3688720, hashMap, "Clover", 8628829, "Cucumber");
        j10.r(5294200, hashMap, "Emerald", 11907932, "Olive");
        j10.r(65280, hashMap, "Green", 43115, "Jade");
        j10.r(2730887, hashMap, "Jungle", 12582656, "Lime");
        j10.r(776785, hashMap, "Malachite", 10026904, "Mint");
        j10.r(11394989, hashMap, "Moss", 3234721, "Azure");
        j10.r(255, hashMap, "Blue", 18347, "Cobalt");
        j10.r(5204422, hashMap, "Indigo", 96647, "Lagoon");
        j10.r(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        j10.r(128, hashMap, "Navy", 3101086, "Sapphire");
        j10.r(7788522, hashMap, "Sky", 32896, "Teal");
        j10.r(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        j10.r(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        j10.r(13148872, hashMap, "Lilac", 11894492, "Lavender");
        j10.r(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        j10.r(6684825, hashMap, "Purple", 14204888, "Thistle");
        j10.r(14315734, hashMap, "Orchid", 2361920, "Violet");
        j10.r(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        j10.r(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        j10.r(7365973, hashMap, "Coffee", 7956873, "Rum");
        j10.r(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        j10.r(12759680, hashMap, "Sand", 8924439, "Sienna");
        j10.r(7864585, hashMap, "Maple", 15787660, "Khaki");
        j10.r(12088115, hashMap, "Copper", 12144200, "Chestnut");
        j10.r(15653316, hashMap, "Almond", 16776656, "Cream");
        j10.r(12186367, hashMap, "Diamond", 11109127, "Honey");
        j10.r(16777200, hashMap, "Ivory", 15392968, "Pearl");
        j10.r(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        j10.r(16777215, hashMap, "White", 8421504, "Gray");
        j10.r(0, hashMap, "Black", 15266260, "Chrome");
        j10.r(3556687, hashMap, "Charcoal", 789277, "Ebony");
        j10.r(12632256, hashMap, "Silver", 16119285, "Smoke");
        j10.r(2499381, hashMap, "Steel", 5220413, "Apple");
        j10.r(8434628, hashMap, "Glacier", 16693933, "Melon");
        j10.r(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        if (hwbVar == null) {
            hwbVar2 = jwb.C0().i(false);
        } else {
            hwbVar2 = hwbVar;
        }
        if (hwbVar2 == null || (i2 = hwbVar2.c) == 0) {
            i2 = am.q(jwb.r0())[0];
        }
        int red = Color.red(i2);
        int green = Color.green(i2);
        int blue = Color.blue(i2);
        int i4 = Integer.MAX_VALUE;
        for (Map.Entry entry : hashMap.entrySet()) {
            Integer num = (Integer) entry.getKey();
            int red2 = Color.red(num.intValue());
            int i5 = (red + red2) / 2;
            int i6 = red - red2;
            int green2 = green - Color.green(num.intValue());
            int blue2 = blue - Color.blue(num.intValue());
            int i7 = ((green2 << 2) * green2) + ((((i5 + 512) * i6) * i6) >> 8) + ((((767 - i5) * blue2) * blue2) >> 8);
            if (i7 < i4) {
                str2 = (String) entry.getValue();
                i4 = i7;
            }
        }
        SecureRandom secureRandom = Utilities.b;
        if (secureRandom.nextInt() % 2 == 0) {
            str = xz6.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        editTextBoldCursor.setText(str);
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        xf xfVar = new xf(editTextBoldCursor, (byte) 2);
        ce ceVar = alertDialog$Builder.a;
        ceVar.setOnShowListener(xfVar);
        eVar.showDialog(ceVar);
        editTextBoldCursor.requestFocus();
        ceVar.d(-1).setOnClickListener(new gi(eVar, editTextBoldCursor, hwbVar, iwbVar, ceVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, xkc xkcVar) {
        if (activity == null) {
            return;
        }
        int x0 = jwb.x0(null, jwb.j5, false);
        int x02 = jwb.x0(null, jwb.h5, false);
        jwb.x0(null, jwb.yj, false);
        jwb.x0(null, jwb.Cj, false);
        jwb.x0(null, jwb.E8, false);
        jwb.x0(null, jwb.G8, false);
        jwb.x0(null, jwb.i6, false);
        jwb.x0(null, jwb.Hi, false);
        jwb.x0(null, jwb.Di, false);
        jwb.x0(null, jwb.Fi, false);
        vy0 i4 = zr8.i(activity, false, 1, null);
        i4.u0 = false;
        ?? ox7Var = new ox7(activity, null);
        ti tiVar = new ti(activity, ox7Var);
        tiVar.setOrientation(0);
        tiVar.setWeightSum(1.0f);
        ox7Var.setAllItemsCount(24);
        ox7Var.setItemCount(5);
        ox7Var.setTextColor(x0);
        ox7Var.setGravity(5);
        ox7Var.setTextOffset(-am.M(12.0f));
        ?? ox7Var2 = new ox7(activity, null);
        ox7Var2.setWrapSelectorWheel(true);
        ox7Var2.setAllItemsCount(60);
        ox7Var2.setItemCount(5);
        ox7Var2.setTextColor(x0);
        ox7Var2.setGravity(3);
        ox7Var2.setTextOffset(am.M(12.0f));
        final ch chVar = new ch(i2, i3, (si) ox7Var, (ui) ox7Var2, i, tiVar);
        tiVar.addView((View) ox7Var, b1f.l(0.5f, 0, 270));
        ox7Var.setFormatter(new ug((byte) 9));
        ox7Var.setOnValueChangedListener(new mx7() {
            @Override
            public final void i(ox7 ox7Var3, int i5) {
                byte b = r2;
                ch chVar2 = chVar;
                switch (b) {
                    case 0:
                        chVar2.a(Boolean.TRUE);
                        return;
                    default:
                        chVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        tiVar.addView((View) ox7Var2, b1f.l(0.5f, 0, 270));
        ox7Var2.setFormatter(new ug((byte) 10));
        ox7Var2.setOnValueChangedListener(new mx7() {
            @Override
            public final void i(ox7 ox7Var3, int i5) {
                byte b = r2;
                ch chVar2 = chVar;
                switch (b) {
                    case 0:
                        chVar2.a(Boolean.TRUE);
                        return;
                    default:
                        chVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        chVar.a(Boolean.FALSE);
        vi viVar = new vi(activity, ox7Var, ox7Var2);
        viVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(x0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        frameLayout.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 8));
        viVar.addView(frameLayout, b1f.t(-1, -2, 51, 22, 0, 0, 4));
        viVar.addView(tiVar, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        l61 l61Var = new l61(null, activity, true);
        l61Var.setRoundRadius(24);
        l61Var.i(jh6.M0(2131745322, null), false, true);
        l61Var.setOnClickListener(new g5(r1, (byte) 1));
        viVar.addView(l61Var, b1f.t(-1, 48, 0, 16, 12, 16, 12));
        i4.N = viVar;
        i4.show();
        i4.setOnDismissListener(new wf(xkcVar, ox7Var, ox7Var2, (byte) 1));
        i4.o0(x02);
        i4.G(x02);
        vy0[] vy0VarArr = {i4};
    }

    public static ce V(Activity activity, final long j, final long j2, String str, final Runnable runnable, ewb ewbVar) {
        String[] strArr;
        boolean z;
        final String str2 = str;
        SharedPreferences sharedPreferences = li7.s1(djc.t0).Z3;
        boolean z2 = true;
        final int[] iArr = new int[1];
        if (j != 0) {
            int i = sharedPreferences.getInt(str2, 0);
            iArr[0] = i;
            if (i == 3) {
                iArr[0] = 2;
            } else if (i == 2) {
                iArr[0] = 3;
            }
            strArr = new String[]{jh6.M0(2131743187, null), jh6.M0(2131745016, null), jh6.M0(2131748450, null), jh6.M0(2131743186, null)};
        } else {
            int i2 = sharedPreferences.getInt(str2, 0);
            iArr[0] = i2;
            if (i2 == 0) {
                iArr[0] = 1;
            } else if (i2 == 1) {
                iArr[0] = 2;
            } else if (i2 == 2) {
                iArr[0] = 0;
            }
            strArr = new String[]{jh6.M0(2131743186, null), jh6.M0(2131743187, null), jh6.M0(2131745016, null), jh6.M0(2131748450, null), jh6.M0(2131747479, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout l = ku2.l(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            ha9 ha9Var = new ha9(activity, ewbVar);
            ha9Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
            ha9Var.setTag(Integer.valueOf(i3));
            a(ha9Var, jwb.g7, jwb.E5, ewbVar);
            String str3 = strArr2[i3];
            if (iArr[0] == i3) {
                z = z2;
            } else {
                z = false;
            }
            ha9Var.b(str3, z);
            l.addView(ha9Var);
            ha9Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = li7.s1(djc.t0).Z3.edit();
                    long j3 = j;
                    int i4 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    String str4 = str2;
                    if (i4 != 0) {
                        int i5 = iArr2[0];
                        if (i5 == 0) {
                            edit.putInt(str4, 0);
                        } else if (i5 == 1) {
                            edit.putInt(str4, 1);
                        } else if (i5 == 2) {
                            edit.putInt(str4, 3);
                        } else if (i5 == 3) {
                            edit.putInt(str4, 2);
                        }
                        pw7.n(djc.t0).f(j3, j2);
                    } else {
                        int i6 = iArr2[0];
                        if (i6 == 0) {
                            edit.putInt(str4, 2);
                        } else if (i6 == 1) {
                            edit.putInt(str4, 0);
                        } else if (i6 == 2) {
                            edit.putInt(str4, 1);
                        } else if (i6 == 3) {
                            edit.putInt(str4, 3);
                        } else if (i6 == 4) {
                            edit.putInt(str4, 4);
                        }
                        if (str4.equals("vibrate_channel")) {
                            pw7.n(djc.t0).g(2);
                        } else if (str4.equals("vibrate_group")) {
                            pw7.n(djc.t0).g(0);
                        } else {
                            boolean equals = str4.equals("vibrate_react");
                            int i7 = djc.t0;
                            if (equals) {
                                pw7.n(i7).g(4);
                            } else {
                                pw7.n(i7).g(1);
                            }
                        }
                    }
                    edit.commit();
                    alertDialog$Builder.a.J0.run();
                    runnable.run();
                }
            });
            i3++;
            str2 = str;
            z2 = true;
        }
        String M0 = jh6.M0(2131743188, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(jh6.M0(2131752564, null), null);
        return ceVar;
    }

    public static ce W(Context context, ewb ewbVar, String[] strArr, int i, String str, String str2, tv2 tv2Var) {
        ewb ewbVar2;
        boolean z;
        int i2;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    ewbVar2 = ewbVar;
                    z = true;
                    break;
                }
            }
        }
        ewbVar2 = ewbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, context);
        int i3 = jwb.L5;
        alertDialog$Builder.l(i, 72, jwb.x0(null, i3, false), null);
        alertDialog$Builder.m(i3, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder V2 = am.V2(str);
        ce ceVar = alertDialog$Builder.a;
        ceVar.U = V2;
        if (z) {
            i2 = 2131746958;
        } else {
            i2 = 2131752884;
        }
        alertDialog$Builder.j(jh6.M0(i2, null), new tg(z, context, atomicBoolean, tv2Var, (byte) 0));
        alertDialog$Builder.g(jh6.M0(2131752879, null), new o(atomicBoolean, tv2Var, (byte) 6));
        ceVar.setOnDismissListener(new ag(atomicBoolean, tv2Var, (byte) 1));
        return ceVar;
    }

    public static void X(int i, long j, int i2, xkc xkcVar) {
        Y(i, j, i2, xkcVar, 0L);
    }

    public static boolean Y(final int r24, final long r25, int r27, defpackage.xkc r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck.Y(int, long, int, xkc, long):boolean");
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, xkc xkcVar) {
        ewb e83Var;
        ewb ewbVar;
        if (arrayList.isEmpty()) {
            xkcVar.a(new HashMap());
            return false;
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        long j2 = 0;
        boolean z = true;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            Long l = (Long) obj;
            int i5 = i3;
            long longValue = l.longValue();
            long M1 = li7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = fi3.j(li7.s1(i).P2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            o5b.v(i, false).P.put(l, Integer.valueOf(i2));
            int i6 = (M1 > j3 ? 1 : (M1 == j3 ? 0 : -1));
            if (i6 > 0) {
                i5++;
            }
            if (i6 > 0 && z && li7.s1(i).a4.getLong(zr8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i7 = i3;
        long max = j2 * Math.max(1, i2);
        if (!z && max > 0) {
            Activity v0 = am.v0();
            e S = LaunchActivity.S();
            if (!PhotoViewer.r0().V0()) {
                if (S != null) {
                    if (!S.hasShownSheet()) {
                        e83Var = S.getResourceProvider();
                        ewbVar = e83Var;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) am.V2(jh6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) am.V2(jh6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', jh6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                        f0(v0, jh6.M0(2131748281, null), spannableStringBuilder, jh6.M0(2131748294, null), jh6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ef(i, max, ewbVar, xkcVar, v0, arrayList, hashMap), ewbVar, true);
                        return true;
                    }
                } else {
                    ewbVar = null;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) am.V2(jh6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.append((CharSequence) am.V2(jh6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', jh6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                    f0(v0, jh6.M0(2131748281, null), spannableStringBuilder2, jh6.M0(2131748294, null), jh6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ef(i, max, ewbVar, xkcVar, v0, arrayList, hashMap), ewbVar, true);
                    return true;
                }
            }
            e83Var = new e83();
            ewbVar = e83Var;
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
            spannableStringBuilder22.append((CharSequence) am.V2(jh6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
            spannableStringBuilder22.append((CharSequence) " ");
            spannableStringBuilder22.append((CharSequence) am.V2(jh6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', jh6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
            f0(v0, jh6.M0(2131748281, null), spannableStringBuilder22, jh6.M0(2131748294, null), jh6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ef(i, max, ewbVar, xkcVar, v0, arrayList, hashMap), ewbVar, true);
            return true;
        }
        xkcVar.a(hashMap);
        return false;
    }

    public static void a(ha9 ha9Var, int i, int i2, ewb ewbVar) {
        for (int i3 = 0; i3 < ha9Var.getChildCount(); i3++) {
            View childAt = ha9Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                hxb.O((RadioButton) childAt, i, i2, ewbVar);
                return;
            }
        }
        ha9Var.a(jwb.w0(i, ewbVar), jwb.w0(i2, ewbVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = li7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = fi3.j(li7.s1(i).P2(j));
        }
        if (M1 > 0 && M1 > li7.s1(i).a4.getLong(zr8.n(j, "ask_paid_message_", "_price"), 0L)) {
            return true;
        }
        return false;
    }

    public static void b(ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3) {
        int i;
        int i2;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i3 = 1;
        int i4 = calendar.get(1);
        int i5 = calendar.get(2);
        int i6 = calendar.get(5);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        int i8 = calendar.get(2);
        int i9 = calendar.get(5);
        ox7Var3.setMaxValue(i7);
        ox7Var3.setMinValue(i4);
        int value = ox7Var3.getValue();
        if (value == i7) {
            i = i8;
        } else {
            i = 11;
        }
        ox7Var2.setMaxValue(i);
        if (value == i4) {
            i2 = i5;
        } else {
            i2 = 0;
        }
        ox7Var2.setMinValue(i2);
        int value2 = ox7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i7 && value2 == i8) {
            actualMaximum = Math.min(i9, actualMaximum);
        }
        ox7Var.setMaxValue(actualMaximum);
        if (value == i4 && value2 == i5) {
            i3 = i6;
        }
        ox7Var.setMinValue(i3);
    }

    public static void b0(bk bkVar, ce ceVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            am.w1(bkVar);
            String obj = bkVar.getText().toString();
            int i = jwb.a;
            iwb iwbVar = new iwb();
            File h = a.h();
            iwbVar.b = new File(h, "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            iwbVar.a = obj;
            jwb.g0 = jwb.a1(jwb.I.j0);
            iwbVar.F = djc.t0;
            jwb.x1(iwbVar, true, true, false);
            ru7.e().k(ru7.t4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), iwbVar);
            ceVar.dismiss();
            SharedPreferences e1 = li7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), jh6.M0(2131751669, null), 1).show();
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    public static long c(l61 l61Var, ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3, ox7 ox7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((ox7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (ox7Var2.getValue() - 120) % 12);
        ox7Var.setMinValue(1);
        ox7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = ox7Var.getValue();
        int value3 = ox7Var3.getValue();
        int value4 = ox7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (l61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            l61Var.setText(jh6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    public static defpackage.ce c0(final int r23, org.telegram.tgnet.TLRPC.TL_error r24, org.telegram.ui.ActionBar.e r25, org.telegram.tgnet.TLObject r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):ce");
    }

    public static void d(ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3) {
        int i;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 1;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        ox7Var3.setMinValue(i3);
        int value = ox7Var3.getValue();
        if (value == i3) {
            i = i4;
        } else {
            i = 0;
        }
        ox7Var2.setMinValue(i);
        int value2 = ox7Var2.getValue();
        if (value == i3 && value2 == i4) {
            i2 = i5;
        }
        ox7Var.setMinValue(i2);
    }

    public static void d0(Context context, ewb ewbVar, String str, TLRPC.WebPage webPage, final xkc xkcVar, y72 y72Var) {
        final View view;
        Activity X = am.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        final ce[] ceVarArr = new ce[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        String M0 = jh6.M0(2131746811, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131746812, null);
        final ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = jwb.j5;
        hxb.X(editTextBoldCursor, i, ewbVar);
        hxb.D(editTextBoldCursor, jwb.Mi, ewbVar);
        editTextBoldCursor.setHint(jh6.M0(2131746810, null));
        editTextBoldCursor.setInputType(17);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setSingleLine(false);
        editTextBoldCursor.setPadding(am.M(16.0f), am.M(13.0f), am.M(16.0f), am.M(13.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(jwb.q6, ewbVar);
        if (str != null) {
            editTextBoldCursor.setText(str);
            editTextBoldCursor.setSelection(str.length());
        }
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                boolean matches;
                if (i2 != 6) {
                    return false;
                }
                gj gjVar = gj.this;
                String trim = gjVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    matches = false;
                } else {
                    matches = ck.a.matcher(trim.trim()).matches();
                }
                if (!matches) {
                    am.C3(gjVar);
                    return true;
                }
                xkcVar.a(trim);
                ce ceVar2 = ceVarArr[0];
                if (ceVar2 != null) {
                    ceVar2.dismiss();
                }
                View view2 = view;
                if (view2 != null) {
                    view2.requestFocus();
                }
                return true;
            }
        });
        ShapeDrawable b0 = jwb.b0(am.M(22.0f), jwb.r1(0.06f, jwb.w0(i, ewbVar)));
        dxb K = hxb.K(0.06f, i);
        editTextBoldCursor.setBackground(b0);
        hxb.j(editTextBoldCursor, b0, K, null, ewbVar);
        LinearLayout j = gp9.j(context, 1);
        j.addView((View) editTextBoldCursor, b1f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
        int i2 = x6d.f;
        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
            x6d x6dVar = new x6d(context, ewbVar);
            x6dVar.setWebPage(webPage);
            j.addView(x6dVar, b1f.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
        }
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        ceVar.a = Math.min(am.M(320.0f), (am.q.x * 85) / 100);
        alertDialog$Builder.j(jh6.M0(2131751313, null), new o(editTextBoldCursor, xkcVar, (byte) 8));
        alertDialog$Builder.g(jh6.M0(2131752564, null), new ug((byte) 7));
        if (y72Var != null) {
            alertDialog$Builder.h(jh6.M0(2131751557, null), new m0(y72Var, (byte) 14));
        }
        ceVarArr[0] = ceVar;
        ceVar.k0 = false;
        ceVar.setOnDismissListener(new o1(editTextBoldCursor, (byte) 2));
        ceVarArr[0].setOnShowListener(new bh(editTextBoldCursor, (byte) 0));
        ceVarArr[0].show();
        TextView textView = (TextView) ceVarArr[0].d(-3);
        if (textView != null) {
            hxb.X(textView, jwb.q7, null);
        }
    }

    public static void e(TextView textView, ox7 ox7Var, ej ejVar, fj fjVar) {
        String str;
        String str2;
        int value = ox7Var.getValue();
        int value2 = ejVar.getValue();
        int value3 = fjVar.getValue();
        Calendar calendar = Calendar.getInstance();
        long currentTimeMillis = System.currentTimeMillis();
        calendar.setTimeInMillis(currentTimeMillis);
        calendar.add(6, value);
        calendar.set(11, value2);
        calendar.set(12, value3);
        calendar.set(13, 0);
        calendar.set(14, 0);
        int timeInMillis = (int) ((calendar.getTimeInMillis() - currentTimeMillis) / 1000);
        int i = timeInMillis / 86400;
        int i2 = (timeInMillis % 86400) / 3600;
        int i3 = (timeInMillis % 3600) / 60;
        String str3 = "";
        if (i <= 0) {
            str = "";
        } else {
            str = jh6.G(i, "Days", new Object[0]);
        }
        if (i2 <= 0) {
            str2 = "";
        } else {
            str2 = jh6.G(i2, "Hours", new Object[0]);
        }
        if (i3 > 0) {
            str3 = jh6.G(i3, "Minutes", new Object[0]);
        }
        textView.setText(jh6.a0(null, null, 2131746832, jh6.a0(null, null, 2131746831, str, str2, str3).trim()));
    }

    public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
        if (tL_error != null && tL_error.code != 406 && tL_error.text != null && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = jh6.M0(2131689472, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            String str = tL_error.text;
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -2120721660:
                    if (str.equals("CHANNELS_ADMIN_LOCATED_TOO_MUCH")) {
                        c = 0;
                        break;
                    }
                    break;
                case -2012133105:
                    if (str.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1763467626:
                    if (str.equals("USERS_TOO_FEW")) {
                        c = 2;
                        break;
                    }
                    break;
                case -538116776:
                    if (str.equals("USER_BLOCKED")) {
                        c = 3;
                        break;
                    }
                    break;
                case -512775857:
                    if (str.equals("USER_RESTRICTED")) {
                        c = 4;
                        break;
                    }
                    break;
                case -454039871:
                    if (str.equals("PEER_FLOOD")) {
                        c = 5;
                        break;
                    }
                    break;
                case -420079733:
                    if (str.equals("BOTS_TOO_MUCH")) {
                        c = 6;
                        break;
                    }
                    break;
                case 98635865:
                    if (str.equals("USER_KICKED")) {
                        c = 7;
                        break;
                    }
                    break;
                case 517420851:
                    if (str.equals("USER_BOT")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 845559454:
                    if (str.equals("YOU_BLOCKED_USER")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 916342611:
                    if (str.equals("USER_ADMIN_INVALID")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 1047173446:
                    if (str.equals("CHAT_ADMIN_BAN_REQUIRED")) {
                        c = 11;
                        break;
                    }
                    break;
                case 1167301807:
                    if (str.equals("USERS_TOO_MUCH")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 1227003815:
                    if (str.equals("USER_ID_INVALID")) {
                        c = '\r';
                        break;
                    }
                    break;
                case 1253103379:
                    if (str.equals("ADMINS_TOO_MUCH")) {
                        c = 14;
                        break;
                    }
                    break;
                case 1355367367:
                    if (str.equals("CHANNELS_TOO_MUCH")) {
                        c = 15;
                        break;
                    }
                    break;
                case 1377621075:
                    if (str.equals("USER_CHANNELS_TOO_MUCH")) {
                        c = 16;
                        break;
                    }
                    break;
                case 1623167701:
                    if (str.equals("USER_NOT_MUTUAL_CONTACT")) {
                        c = 17;
                        break;
                    }
                    break;
                case 1754587486:
                    if (str.equals("CHAT_ADMIN_INVITE_REQUIRED")) {
                        c = 18;
                        break;
                    }
                    break;
                case 1916725894:
                    if (str.equals("USER_PRIVACY_RESTRICTED")) {
                        c = 19;
                        break;
                    }
                    break;
                case 1965565720:
                    if (str.equals("USER_ALREADY_PARTICIPANT")) {
                        c = 20;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    ceVar.U = jh6.M0(2131748485, null);
                    break;
                case 1:
                    ceVar.U = jh6.M0(2131746250, null);
                    break;
                case 2:
                    ceVar.U = jh6.M0(2131751707, null);
                    break;
                case 3:
                case '\b':
                case '\r':
                    if (z) {
                        ceVar.U = jh6.M0(2131752230, null);
                        break;
                    } else {
                        ceVar.U = jh6.M0(2131749119, null);
                        break;
                    }
                case 4:
                    ceVar.U = jh6.M0(2131743302, null);
                    break;
                case 5:
                    ceVar.U = jh6.M0(2131747788, null);
                    alertDialog$Builder.g(jh6.M0(2131748058, null), new i6(eVar, (byte) 1));
                    break;
                case 6:
                    if (z) {
                        ceVar.U = jh6.M0(2131752228, null);
                        break;
                    } else {
                        ceVar.U = jh6.M0(2131749117, null);
                        break;
                    }
                case 7:
                case 11:
                    if (tLObject instanceof TLRPC.TL_channels_inviteToChannel) {
                        ceVar.U = jh6.M0(2131754357, null);
                        break;
                    } else {
                        ceVar.U = jh6.M0(2131754470, null);
                        break;
                    }
                case '\t':
                    ceVar.U = jh6.M0(2131742319, null);
                    break;
                case '\n':
                    ceVar.U = jh6.M0(2131754458, null);
                    break;
                case '\f':
                    if (z) {
                        ceVar.U = jh6.M0(2131752231, null);
                        break;
                    } else {
                        ceVar.U = jh6.M0(2131749120, null);
                        break;
                    }
                case 14:
                    if (z) {
                        ceVar.U = jh6.M0(2131752229, null);
                        break;
                    } else {
                        ceVar.U = jh6.M0(2131749118, null);
                        break;
                    }
                case 15:
                    ceVar.S = jh6.M0(2131752242, null);
                    if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                        ceVar.U = jh6.M0(2131752244, null);
                        break;
                    } else {
                        ceVar.U = jh6.M0(2131752243, null);
                        break;
                    }
                case 16:
                    ceVar.S = jh6.M0(2131752242, null);
                    ceVar.U = jh6.M0(2131743331, null);
                    break;
                case 17:
                    if (z) {
                        ceVar.U = jh6.M0(2131752227, null);
                        break;
                    } else {
                        ceVar.U = jh6.M0(2131749116, null);
                        break;
                    }
                case 18:
                    ceVar.U = jh6.M0(2131754469, null);
                    break;
                case 19:
                    if (z2) {
                        ceVar.U = jh6.M0(2131748841, null);
                        break;
                    } else if (z) {
                        ceVar.U = jh6.M0(2131748842, null);
                        break;
                    } else {
                        ceVar.U = jh6.M0(2131748839, null);
                        break;
                    }
                case 20:
                    ceVar.S = jh6.M0(2131742877, null);
                    ceVar.U = jh6.M0(2131742947, null);
                    break;
                default:
                    ceVar.U = jh6.M0(2131751064, null) + "\n" + tL_error.text;
                    break;
            }
            j10.u(null, 2131747489, alertDialog$Builder, null);
        }
    }

    public static void f(int i, TLRPC.Chat chat, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers) {
        TLRPC.User user;
        if (tL_messages_invitedUsers != null && !tL_messages_invitedUsers.missing_invitees.isEmpty() && chat != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList<TLRPC.TL_missingInvitee> arrayList4 = tL_messages_invitedUsers.missing_invitees;
            int size = arrayList4.size();
            int i2 = 0;
            while (i2 < size) {
                TLRPC.TL_missingInvitee tL_missingInvitee = arrayList4.get(i2);
                i2++;
                TLRPC.TL_missingInvitee tL_missingInvitee2 = tL_missingInvitee;
                if (tL_messages_invitedUsers.updates != null) {
                    for (int i3 = 0; i3 < tL_messages_invitedUsers.updates.users.size(); i3++) {
                        user = tL_messages_invitedUsers.updates.users.get(i3);
                        if (user.id == tL_missingInvitee2.user_id) {
                            break;
                        }
                    }
                }
                user = null;
                if (user == null) {
                    user = li7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
                }
                if (user != null) {
                    arrayList.add(user);
                    if (tL_missingInvitee2.premium_required_for_pm) {
                        arrayList2.add(Long.valueOf(user.id));
                    }
                    if (tL_missingInvitee2.premium_would_allow_invite) {
                        arrayList3.add(Long.valueOf(user.id));
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                am.g3(new ad7(i, chat, arrayList, arrayList2, arrayList3, (byte) 1), 200L);
            }
        }
    }

    public static ce f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, xkc xkcVar, ewb ewbVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        if (activity == null) {
            xkcVar.a(Boolean.FALSE);
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, activity);
        ri2[] ri2VarArr = new ri2[1];
        boolean[] zArr = {false};
        zb zbVar = new zb(activity, (byte) 10);
        ru7.i(zbVar);
        hxb.X(zbVar, jwb.j5, ewbVar);
        zbVar.setTextSize(1, 16.0f);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        zbVar.setGravity(i | 48);
        zbVar.setText(charSequence);
        li liVar = new li(activity, ri2VarArr, (byte) 1);
        ce ceVar = alertDialog$Builder.a;
        ceVar.H = (byte) 6;
        alertDialog$Builder.n(liVar);
        TextView textView = new TextView(activity);
        ah4.w(textView, jwb.E8, ewbVar, 1, 20.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (jh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        liVar.addView(textView, b1f.d(-1, -2.0f, i3 | 48, 24.0f, 8.0f, 24.0f, 0.0f));
        if (jh6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        liVar.addView(zbVar, b1f.d(-2, -2.0f, i4 | 48, 24.0f, 48.0f, 24.0f, 6.0f));
        if (!TextUtils.isEmpty(charSequence2)) {
            ri2 ri2Var = new ri2(1, ewbVar, activity);
            ri2VarArr[0] = ri2Var;
            int i7 = jwb.i6;
            pg0 f0 = jwb.f0(jwb.w0(i7, ewbVar), 7, am.M(12.0f));
            dxb M2 = hxb.M(i7);
            ri2Var.setBackground(f0);
            hxb.j(ri2Var, f0, null, M2, ewbVar);
            ri2VarArr[0].setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ri2VarArr[0].getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (jh6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            layoutParams.gravity = i5 | 16;
            ri2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
            ri2VarArr[0].e(charSequence2, "", false, false, false);
            ri2 ri2Var2 = ri2VarArr[0];
            if (jh6.a0) {
                i6 = am.M(4.0f);
            } else {
                i6 = 0;
            }
            int M3 = am.M(12.0f);
            if (jh6.a0) {
                M = 0;
            } else {
                M = am.M(4.0f);
            }
            ri2Var2.setPadding(i6, M3, M, am.M(12.0f));
            liVar.addView(ri2VarArr[0], b1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
            ri2VarArr[0].setOnClickListener(new we(zArr, (byte) 0));
        }
        alertDialog$Builder.j(str2, new xe((byte) 0, xkcVar, zArr));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        if (z) {
            ceVar.V0 = true;
        }
        ceVar.show();
        return ceVar;
    }

    public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3) {
        long j3;
        int i2;
        long j4;
        int i3;
        int i4;
        int i5;
        long j5;
        int i6;
        int i7;
        boolean z;
        boolean z2;
        String G;
        int i8;
        int i9;
        int i10;
        int value = ox7Var.getValue();
        int value2 = ox7Var2.getValue();
        int value3 = ox7Var3.getValue();
        Calendar calendar = Calendar.getInstance();
        long currentTimeMillis = System.currentTimeMillis();
        calendar.setTimeInMillis(currentTimeMillis);
        int i11 = calendar.get(1);
        calendar.get(6);
        if (j2 > 0) {
            i2 = i11;
            calendar.setTimeInMillis((j2 * 1000) + currentTimeMillis);
            calendar.set(11, 23);
            calendar.set(12, 59);
            calendar.set(13, 59);
            calendar.set(14, 0);
            j3 = currentTimeMillis;
            i3 = (int) ChronoUnit.DAYS.between(Instant.ofEpochMilli(currentTimeMillis).atZone(ZoneId.systemDefault()).f(), Instant.ofEpochMilli(calendar.getTimeInMillis()).atZone(ZoneId.systemDefault()).f());
            j4 = calendar.getTimeInMillis();
            i4 = 23;
            i5 = 59;
        } else {
            j3 = currentTimeMillis;
            i2 = i11;
            j4 = j2;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        int i12 = i5;
        if (j > 0) {
            j5 = TimeUnit.SECONDS.toMillis(j);
        } else {
            j5 = 60000;
        }
        long j6 = j5;
        long j7 = j3 + j6;
        calendar.setTimeInMillis(j7);
        int i13 = calendar.get(11);
        int i14 = calendar.get(12);
        long j8 = j4;
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(6, value);
        calendar.set(11, value2);
        calendar.set(12, value3);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        ox7Var.setMinValue(0);
        int i15 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i15 > 0) {
            ox7Var.setMaxValue(i3);
        }
        int value4 = ox7Var.getValue();
        if (value4 == 0) {
            i6 = i13;
        } else {
            i6 = 0;
        }
        ox7Var2.setMinValue(i6);
        if (i15 > 0) {
            if (value4 == i3) {
                i10 = i4;
            } else {
                i10 = 23;
            }
            ox7Var2.setMaxValue(i10);
        }
        int value5 = ox7Var2.getValue();
        if (value4 == 0 && value5 == i13) {
            i7 = i14;
        } else {
            i7 = 0;
        }
        ox7Var3.setMinValue(i7);
        if (i15 > 0) {
            if (value4 == i3 && value5 == i4) {
                i9 = i12;
            } else {
                i9 = 59;
            }
            ox7Var3.setMaxValue(i9);
        }
        int value6 = ox7Var3.getValue();
        if (timeInMillis <= j7) {
            calendar.setTimeInMillis(j7);
        } else if (i15 > 0 && timeInMillis > j8) {
            calendar.setTimeInMillis(j8);
        }
        int i16 = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(6, value4);
        calendar.set(11, value5);
        calendar.set(12, value6);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis2 = calendar.getTimeInMillis();
        if (textView != null) {
            if (value4 == 0) {
                i8 = 0;
            } else if (i2 == i16) {
                i8 = 1;
            } else {
                i8 = 2;
            }
            textView.setText(jh6.D0().w0((i * 3) + i8).format(timeInMillis2));
        }
        if (textView2 != null) {
            int i17 = (int) ((timeInMillis2 - j3) / 1000);
            if (i17 > 86400) {
                z2 = false;
                G = jh6.G(Math.round(i17 / 86400.0f), "DaysSchedule", new Object[0]);
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (i17 >= 3600) {
                    G = jh6.G(Math.round(i17 / 3600.0f), "HoursSchedule", new Object[0]);
                } else if (i17 >= 60) {
                    G = jh6.G(Math.round(i17 / 60.0f), "MinutesSchedule", new Object[0]);
                } else {
                    G = jh6.G(i17, "SecondsSchedule", new Object[0]);
                }
            }
            if (textView2.getTag() != null) {
                z = true;
                Object[] objArr = new Object[1];
                objArr[z2 ? 1 : 0] = G;
                textView2.setText(jh6.a0("VoipChannelScheduleInfo", null, 2131743034, objArr));
            } else {
                z = true;
                Object[] objArr2 = new Object[1];
                objArr2[z2 ? 1 : 0] = G;
                textView2.setText(jh6.a0("VoipGroupScheduleInfo", null, 2131742913, objArr2));
            }
        } else {
            z = true;
            z2 = false;
        }
        if (timeInMillis - j3 > j6) {
            return z;
        }
        return z2;
    }

    public static void g0(org.telegram.ui.ActionBar.e r29, long r30, final org.telegram.tgnet.TLRPC.User r32, final org.telegram.tgnet.TLRPC.Chat r33, final org.telegram.tgnet.TLRPC.EncryptedChat r34, final boolean r35, org.telegram.tgnet.TLRPC.ChatFull r36, final defpackage.sk7 r37, defpackage.ewb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck.g0(org.telegram.ui.ActionBar.e, long, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, boolean, org.telegram.tgnet.TLRPC$ChatFull, sk7, ewb):void");
    }

    public static boolean h(Context context, int i, long j, boolean z) {
        TLRPC.Chat M0;
        if (fi3.y(j) && (M0 = li7.s1(i).M0(Long.valueOf(-j))) != null && M0.slowmode_enabled && !ve2.N(M0)) {
            if (!z) {
                TLRPC.ChatFull N0 = li7.s1(i).N0(M0.id);
                if (N0 == null) {
                    N0 = zk7.a0(i).F0(M0.id, ve2.T(M0), new CountDownLatch(1), false, false, 0);
                }
                if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                    z = true;
                }
            }
            if (z) {
                K(context, M0.title, jh6.M0(2131744952, null)).o();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void h0(hw1 hw1Var, ca7 ca7Var, long j, ewb ewbVar, pn1 pn1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        int M;
        int M2;
        if (hw1Var.getParentActivity() != null && ca7Var != null) {
            k5 accountInstance = hw1Var.getAccountInstance();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                user = li7.s1(accountInstance.a).X1(Long.valueOf(j));
            } else {
                user = null;
            }
            if (i < 0) {
                chat = li7.s1(accountInstance.a).M0(Long.valueOf(-j));
            } else {
                chat = null;
            }
            if (user != null || chat != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, hw1Var.getParentActivity());
                ce ceVar = alertDialog$Builder.a;
                ceVar.N0 = false;
                ceVar.O = new o1(pn1Var, (byte) 3);
                ceVar.S = jh6.M0(2131753678, null);
                if (user != null) {
                    ceVar.U = am.V2(jh6.a0("BlockUserReplyAlert", null, 2131753672, rjc.k(user, true)));
                } else {
                    ceVar.U = am.V2(jh6.a0("BlockUserReplyAlert", null, 2131753672, chat.title));
                }
                LinearLayout linearLayout = new LinearLayout(hw1Var.getParentActivity());
                linearLayout.setOrientation(1);
                ri2[] ri2VarArr = {new ri2(1, ewbVar, hw1Var.getParentActivity())};
                ri2VarArr[0].setBackgroundDrawable(jwb.M0(false));
                ri2VarArr[0].setTag(0);
                ri2VarArr[0].e(jh6.M0(2131751461, null), "", true, false, false);
                ri2 ri2Var = ri2VarArr[0];
                if (jh6.a0) {
                    M = am.M(16.0f);
                } else {
                    M = am.M(8.0f);
                }
                if (jh6.a0) {
                    M2 = am.M(8.0f);
                } else {
                    M2 = am.M(16.0f);
                }
                ri2Var.setPadding(M, 0, M2, 0);
                linearLayout.addView(ri2VarArr[0], b1f.o(-1, -2));
                ri2VarArr[0].setOnClickListener(new cf(ri2VarArr, (byte) 1));
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(jh6.M0(2131753681, null), new di(user, accountInstance, hw1Var, chat, ca7Var, ri2VarArr, ewbVar));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                hw1Var.showDialog(ceVar);
                TextView textView = (TextView) ceVar.d(-1);
                if (textView != null) {
                    hxb.X(textView, jwb.q7, null);
                }
            }
        }
    }

    public static ce i(Activity activity, yj yjVar) {
        if (djc.c() < 2) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        ce ceVar = alertDialog$Builder.a;
        ed edVar = ceVar.J0;
        ce[] ceVarArr = new ce[1];
        LinearLayout l = ku2.l(activity, 1);
        for (int i = 0; i < 4; i++) {
            if (djc.h(i).f() != null) {
                l5 l5Var = new l5(activity, false);
                l5Var.f = i;
                TLRPC.User f = djc.h(i).f();
                zc0 zc0Var = l5Var.e;
                zc0Var.q(f);
                l5Var.a.l(px2.m(0, f.first_name, f.last_name), false);
                lf0 lf0Var = l5Var.c;
                lf0Var.getImageReceiver().d = i;
                lf0Var.g(f, zc0Var);
                l5Var.d.setVisibility(4);
                l5Var.setPadding(am.M(14.0f), 0, am.M(14.0f), 0);
                l5Var.setBackgroundDrawable(jwb.M0(false));
                l.addView(l5Var, b1f.o(-1, 50));
                l5Var.setOnClickListener(new c0(ceVarArr, edVar, yjVar, (byte) 4));
            }
        }
        ceVar.S = jh6.M0(2131745321, null);
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(jh6.M0(2131752564, null), null);
        ceVarArr[0] = ceVar;
        return ceVar;
    }

    public static void i0(Context context, int i, long j) {
        vy0 h = gp9.h(1, null, context, false);
        LinearLayout j2 = gp9.j(context, 1);
        j2.setPadding(am.M(16.0f), 0, am.M(16.0f), am.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, b1f.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232800);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, b1f.e(-1, -1, 17));
        int M = am.M(80.0f);
        int i2 = jwb.Di;
        ShapeDrawable K = jwb.K(M, jwb.x0(null, i2, false));
        dxb M2 = hxb.M(i2);
        frameLayout2.setBackground(K);
        hxb.j(frameLayout2, K, M2, null, null);
        frameLayout.addView(frameLayout2, b1f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        int i3 = jwb.G6;
        ah4.w(textView, i3, null, 1, 20.0f);
        textView.setText(jh6.M0(2131752599, null));
        textView.setGravity(17);
        TextView m = zr8.m(j2, textView, b1f.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
        hxb.X(m, i3, null);
        m.setTextSize(1, 14.0f);
        gp9.r(null, null, 2131752600, new Object[]{fi3.k(i, j)}, m);
        m.setGravity(17);
        j2.addView(m, b1f.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
        l61 l61Var = new l61(null, context, true);
        l61Var.i(jh6.M0(2131752601, null), false, true);
        j2.addView(l61Var, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
        h.N = j2;
        l61Var.setOnClickListener(new ci(i, l61Var, h, j));
        h.F();
        h.show();
    }

    public static ce j(Context context, ewb ewbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        String M0 = jh6.M0(2131754228, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.U = M0;
        int i = jwb.L5;
        alertDialog$Builder.l(2131624119, 72, jwb.x0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(jh6.M0(2131746958, null), new jh(context, (byte) 0));
        alertDialog$Builder.g(jh6.M0(2131751731, null), null);
        return ceVar;
    }

    public static void j0(String str, e eVar) {
        String G;
        if (str != null && str.startsWith("FLOOD_WAIT") && eVar != null && eVar.getParentActivity() != null) {
            int intValue = Utilities.z(str).intValue();
            if (intValue < 60) {
                G = jh6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = jh6.G(intValue / 60, "Minutes", new Object[0]);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = jh6.M0(2131689472, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.a0("FloodWaitTime", null, 2131750640, G);
            alertDialog$Builder.j(jh6.M0(2131747489, null), null);
            eVar.showDialog(ceVar, true, null);
        }
    }

    public static void k(Context context, ewb ewbVar, ak akVar) {
        int x0;
        int x02;
        int x03;
        int x04;
        int x05;
        if (context == null) {
            return;
        }
        int i = jwb.j5;
        if (ewbVar != null) {
            x0 = ewbVar.g(i);
            x02 = ewbVar.g(jwb.h5);
            ewbVar.g(jwb.yj);
            ewbVar.g(jwb.Cj);
            ewbVar.g(jwb.E8);
            ewbVar.g(jwb.G8);
            ewbVar.g(jwb.i6);
            x03 = ewbVar.g(jwb.Hi);
            x04 = ewbVar.g(jwb.Di);
            x05 = ewbVar.g(jwb.Fi);
        } else {
            x0 = jwb.x0(null, i, false);
            x02 = jwb.x0(null, jwb.h5, false);
            jwb.x0(null, jwb.yj, false);
            jwb.x0(null, jwb.Cj, false);
            jwb.x0(null, jwb.E8, false);
            jwb.x0(null, jwb.G8, false);
            jwb.x0(null, jwb.i6, false);
            x03 = jwb.x0(null, jwb.Hi, false);
            x04 = jwb.x0(null, jwb.Di, false);
            x05 = jwb.x0(null, jwb.Fi, false);
        }
        int i2 = x04;
        int i3 = x05;
        int i4 = x02;
        int i5 = x03;
        xhd xhdVar = new xhd(context, ewbVar);
        ((vy0) xhdVar.a).u0 = false;
        int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        jj jjVar = new jj(context, ewbVar, iArr);
        jjVar.setMinValue(0);
        jjVar.setMaxValue(16);
        jjVar.setTextColor(x0);
        jjVar.setValue(0);
        jjVar.setFormatter(new ih(iArr, (byte) 0));
        kj kjVar = new kj(context, jjVar, (byte) 0);
        kjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        kjVar.addView(frameLayout, b1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131753863, null));
        textView.setTextColor(x0);
        ku2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        kjVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        lj ljVar = new lj(context, true, true, false, (byte) 0);
        linearLayout.addView(jjVar, b1f.l(1.0f, 0, 270));
        ljVar.setPadding(0, 0, 0, 0);
        ljVar.setGravity(17);
        ljVar.setTextColor(i5);
        ljVar.setTextSize(am.M(14.0f));
        ljVar.setTypeface(am.o());
        int M = am.M(8.0f);
        ljVar.setBackgroundDrawable(jwb.i0(M, M, M, M, i2, i3, i3));
        kjVar.addView(ljVar, b1f.t(-1, 48, 83, 16, 15, 16, 16));
        ljVar.setText(jh6.M0(2131751393, null));
        jjVar.setOnValueChangedListener(new m0(ljVar, (byte) 15));
        ljVar.setOnClickListener(new vg(iArr, jjVar, akVar, xhdVar, (byte) 1));
        vy0 vy0Var = (vy0) xhdVar.a;
        vy0Var.N = kjVar;
        vy0Var.show();
        vy0Var.o0(i4);
        vy0Var.G(i4);
    }

    public static void k0(Context context, ewb ewbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
        TLObject b2 = li7.s1(i).b2(j);
        LinearLayout j2 = gp9.j(context, 1);
        j2.addView(new c2b(context, starGift, b2), b1f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(context);
        hxb.X(textView, jwb.j5, ewbVar);
        textView.setTextSize(1, 16.0f);
        gp9.r(null, null, 2131749341, new Object[]{fi3.G(null, null, b2)}, textView);
        j2.addView(textView, b1f.t(-1, -2, 48, 24, 0, 24, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        alertDialog$Builder.n(j2);
        alertDialog$Builder.j(jh6.M0(2131749342, null), new ne(runnable, (byte) 1));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    public static xhd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, xkc xkcVar, Runnable runnable, boolean z, boolean z2, ewb ewbVar) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        xhd xhdVar = new xhd(context, ewbVar);
        ((vy0) xhdVar.a).u0 = false;
        ox7 ox7Var = new ox7(context, ewbVar);
        ox7Var.setTextOffset(am.M(10.0f));
        ox7Var.setItemCount(5);
        ox7 ox7Var2 = new ox7(context, ewbVar);
        ox7Var2.setItemCount(5);
        ox7Var2.setTextOffset(-am.M(10.0f));
        ox7 ox7Var3 = new ox7(context, ewbVar);
        ox7Var3.setItemCount(5);
        ox7Var3.setTextOffset(-am.M(24.0f));
        bj bjVar = new bj(context, ox7Var, ox7Var2, ox7Var3);
        bjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        bjVar.addView(frameLayout, b1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        ah4.w(textView, jwb.j5, ewbVar, 1, 20.0f);
        frameLayout.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        bjVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1) - 149;
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i4 = calendar.get(5);
        int i5 = calendar.get(2);
        int i6 = calendar.get(1);
        int i7 = i6 + 1;
        re reVar = new re(ox7Var3, i7, ox7Var, ox7Var2, i6, i5, i4);
        System.currentTimeMillis();
        TextView textView2 = new TextView(context);
        linearLayout.addView(ox7Var, b1f.l(0.25f, 0, 270));
        ox7Var.setMinValue(1);
        ox7Var.setMaxValue(31);
        ox7Var.setWrapSelectorWheel(false);
        ox7Var.setFormatter(new e((byte) 16));
        m0 m0Var = new m0(reVar, (byte) 9);
        ox7Var.setOnScrollListener(m0Var);
        ox7Var2.setMinValue(0);
        ox7Var2.setMaxValue(11);
        ox7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(ox7Var2, b1f.l(0.5f, 0, 270));
        ox7Var2.setFormatter(new e((byte) 17));
        ox7Var2.setOnScrollListener(m0Var);
        ox7Var3.setMinValue(i3);
        ox7Var3.setMaxValue(i7);
        ox7Var3.setWrapSelectorWheel(false);
        ox7Var3.setFormatter(new se(i7, (byte) 0));
        linearLayout.addView(ox7Var3, b1f.l(0.25f, 0, 270));
        ox7Var3.setOnScrollListener(m0Var);
        if (tL_birthday != null) {
            ox7Var.setValue(tL_birthday.day);
            ox7Var2.setValue(tL_birthday.month - 1);
            if ((tL_birthday.flags & 1) != 0) {
                ox7Var3.setValue(tL_birthday.year);
            } else {
                ox7Var3.setValue(i7);
            }
        } else {
            ox7Var.setValue(calendar.get(5));
            ox7Var2.setValue(calendar.get(2));
            ox7Var3.setValue(i7);
        }
        reVar.run();
        if (runnable != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            hc6 hc6Var = new hc6(context, null);
            hc6Var.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
            hc6Var.setTextSize(1, 13.0f);
            hxb.X(hc6Var, jwb.q5, ewbVar);
            hxb.G(hc6Var, jwb.Xc, ewbVar);
            hc6Var.setGravity(17);
            frameLayout2.addView(hc6Var, b1f.e(-2, -2, 17));
            bjVar.addView(frameLayout2, b1f.o(-1, -2));
            int i8 = djc.t0;
            ae aeVar = new ae(i8, hc6Var, (byte) 1);
            aeVar.run();
            ru7.f(i8).h(frameLayout2, ru7.m0, new rg2(aeVar, (byte) 3));
            px2.r(i8).D(false);
        }
        if (z) {
            l61 l61Var = new l61(ewbVar, context, false);
            l61Var.i(jh6.M0(2131751629, null), false, true);
            l61Var.setOnClickListener(new te(ox7Var3, i7, reVar, (byte) 0));
            bjVar.addView(l61Var, b1f.t(-1, 48, 83, 16, 15, 16, 4));
        }
        textView2.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        textView2.setGravity(17);
        hxb.X(textView2, jwb.Hi, ewbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(am.o());
        textView2.setText(str2);
        int M = am.M(24.0f);
        int i9 = jwb.Di;
        int w0 = jwb.w0(i9, ewbVar);
        int i10 = jwb.Fi;
        int w02 = jwb.w0(i10, ewbVar);
        pg0 i0 = jwb.i0(M, M, M, M, w0, w02, w02);
        dxb M2 = hxb.M(i9);
        dxb M3 = hxb.M(i10);
        textView2.setBackground(i0);
        hxb.j(textView2, i0, M2, M3, ewbVar);
        n7f.b(textView2, 0.02f, 1.2f);
        if (z) {
            i = 0;
        } else {
            i = 15;
        }
        if (z2) {
            i2 = 0;
        } else {
            i2 = 16;
        }
        bjVar.addView(textView2, b1f.t(-1, 48, 83, 16, i, 16, i2));
        textView2.setOnClickListener(new ue(ox7Var, ox7Var2, ox7Var3, i7, xhdVar, xkcVar));
        if (z2) {
            l61 l61Var2 = new l61(ewbVar, context, false);
            l61Var2.i(jh6.M0(2131753701, null), false, true);
            l61Var2.f();
            l61Var2.setOnClickListener(new t(xhdVar, xkcVar, (byte) 12));
            bjVar.addView(l61Var2, b1f.t(-1, 48, 83, 16, 4, 16, 16));
        }
        ((vy0) xhdVar.a).N = bjVar;
        return xhdVar;
    }

    public static void l0(Context context, ewb ewbVar, String str, boolean z, final qkc qkcVar) {
        int i;
        if (!am.F1(context)) {
            return;
        }
        final ce[] ceVarArr = new ce[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        String M0 = jh6.M0(2131747437, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 14.0f);
        int i2 = jwb.j5;
        hxb.X(textView, i2, ewbVar);
        textView.setGravity(17);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(am.M(14.0f), am.M(12.0f), am.M(14.0f), am.M(12.0f));
        ShapeDrawable b0 = jwb.b0(am.M(22.0f), jwb.r1(0.06f, jwb.w0(i2, ewbVar)));
        dxb K = hxb.K(0.06f, i2);
        textView.setBackground(b0);
        hxb.j(textView, b0, K, null, ewbVar);
        final ri2 ri2Var = new ri2(1, ewbVar, context);
        ri2Var.setMultiline(true);
        ri2Var.getTextView().getLayoutParams().width = -1;
        ri2Var.getTextView().setSingleLine(false);
        ri2Var.getTextView().setMaxLines(3);
        ri2Var.getTextView().setTextSize(1, 16.0f);
        if (z) {
            i = 2131752852;
        } else {
            i = 2131752851;
        }
        ri2Var.e(jh6.M0(i, null), "", false, false, false);
        ri2Var.setOnClickListener(new ke(ri2Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView, b1f.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
        linearLayout.addView(ri2Var, b1f.t(-1, -2, 3, 8, 6, 8, 4));
        alertDialog$Builder.n(linearLayout);
        ceVar.a = Math.min(am.M(320.0f), (am.q.x * 85) / 100);
        alertDialog$Builder.j(jh6.M0(2131747475, null), new ud() {
            @Override
            public final void p(ce ceVar2, int i3) {
                byte b = r4;
                ce[] ceVarArr2 = ceVarArr;
                ri2 ri2Var2 = ri2Var;
                qkc qkcVar2 = qkcVar;
                switch (b) {
                    case 0:
                        qkcVar2.a(Boolean.TRUE, Boolean.valueOf(ri2Var2.b()));
                        ce ceVar3 = ceVarArr2[0];
                        if (ceVar3 != null) {
                            ceVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        qkcVar2.a(Boolean.FALSE, Boolean.valueOf(ri2Var2.b()));
                        ce ceVar4 = ceVarArr2[0];
                        if (ceVar4 != null) {
                            ceVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        alertDialog$Builder.g(jh6.M0(2131752564, null), new ud() {
            @Override
            public final void p(ce ceVar2, int i3) {
                byte b = r4;
                ce[] ceVarArr2 = ceVarArr;
                ri2 ri2Var2 = ri2Var;
                qkc qkcVar2 = qkcVar;
                switch (b) {
                    case 0:
                        qkcVar2.a(Boolean.TRUE, Boolean.valueOf(ri2Var2.b()));
                        ce ceVar3 = ceVarArr2[0];
                        if (ceVar3 != null) {
                            ceVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        qkcVar2.a(Boolean.FALSE, Boolean.valueOf(ri2Var2.b()));
                        ce ceVar4 = ceVarArr2[0];
                        if (ceVar4 != null) {
                            ceVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        ceVarArr[0] = alertDialog$Builder.o();
    }

    public static void m(org.telegram.ui.ActionBar.e r30, java.util.concurrent.atomic.AtomicBoolean r31, org.telegram.tgnet.TLRPC.User r32, java.lang.Runnable r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck.m(org.telegram.ui.ActionBar.e, java.util.concurrent.atomic.AtomicBoolean, org.telegram.tgnet.TLRPC$User, java.lang.Runnable):void");
    }

    public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, u11 u11Var, TLRPC.WebPage webPage, ewb ewbVar) {
        String scheme;
        boolean z5;
        boolean z6;
        if (!am.F1(context)) {
            return;
        }
        if (str == null) {
            scheme = null;
        } else {
            scheme = Uri.parse(str).getScheme();
        }
        if (!v11.h(str) && z3 && !"mailto".equalsIgnoreCase(scheme)) {
            String d = v11.d(str, z);
            pg2 pg2Var = new pg2(context, str, j, z2, u11Var);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
            String M0 = jh6.M0(2131747437, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            TextView textView = new TextView(context);
            textView.setText(d);
            textView.setTextSize(1, 14.0f);
            int i = jwb.j5;
            hxb.X(textView, i, ewbVar);
            textView.setGravity(17);
            textView.setMaxLines(5);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(am.M(14.0f), am.M(12.0f), am.M(14.0f), am.M(12.0f));
            ShapeDrawable b0 = jwb.b0(am.M(22.0f), jwb.r1(0.06f, jwb.w0(i, ewbVar)));
            dxb K = hxb.K(0.06f, i);
            textView.setBackground(b0);
            hxb.j(textView, b0, K, null, ewbVar);
            LinearLayout j2 = gp9.j(context, 1);
            j2.addView(textView, b1f.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
            int i2 = x6d.f;
            if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                x6d x6dVar = new x6d(context, ewbVar);
                x6dVar.setWebPage(webPage);
                j2.addView(x6dVar, b1f.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
            }
            alertDialog$Builder.n(j2);
            ceVar.a = Math.min(am.M(320.0f), (am.q.x * 85) / 100);
            alertDialog$Builder.j(jh6.M0(2131747475, null), new m0(pg2Var, (byte) 16));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            alertDialog$Builder.o();
            return;
        }
        Uri parse = Uri.parse(str);
        if (j == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$")) {
            z6 = true;
        } else {
            z6 = false;
        }
        v11.t(context, parse, z5, z2, z6, u11Var, null, false, true, false, false);
    }

    public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        ?? r5;
        Context context = eVar.getContext();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        hc6 hc6Var = new hc6(context, null);
        ru7.i(hc6Var);
        hxb.X(hc6Var, jwb.j5, null);
        hxb.G(hc6Var, jwb.Xc, null);
        hc6Var.setTextSize(1, 16.0f);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        hc6Var.setGravity(i | 48);
        FrameLayout frameLayout = new FrameLayout(context);
        ce ceVar = alertDialog$Builder.a;
        ceVar.H = (byte) 6;
        alertDialog$Builder.n(frameLayout);
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.s(am.M(18.0f));
        lf0 lf0Var = new lf0(context);
        lf0Var.setRoundRadius(am.M(20.0f));
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(lf0Var, b1f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        kua kuaVar = new kua(context);
        hxb.W(kuaVar, jwb.E8, null);
        kuaVar.setTextSize(20);
        kuaVar.setTypeface(am.o());
        if (jh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        kuaVar.setGravity(i3 | 16);
        kuaVar.setEllipsizeByGradient(true);
        kuaVar.l(user.first_name, false);
        if (user.scam) {
            kuaVar.i(jwb.f1);
        } else if (user.fake) {
            kuaVar.i(jwb.g1);
        } else if (user.verified) {
            Drawable e = j10.e(context, 2131232826);
            int i11 = jwb.z9;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hxb.x(kuaVar, e, i11, null, mode);
            Drawable e2 = j10.e(context, 2131232827);
            hxb.x(kuaVar, e2, jwb.A9, null, mode);
            kuaVar.i(new zo2(e, e2));
        }
        TextView textView = new TextView(context);
        hxb.X(textView, jwb.m5, null);
        zr8.w(textView, 1, 14.0f, 1, 1);
        textView.setSingleLine(true);
        if (jh6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new me(user, eVar, alertDialog$Builder, (byte) 0));
        SpannableString valueOf = SpannableString.valueOf(jh6.M0(2131748062, null).concat("  "));
        wo2 wo2Var = new wo2(2131230878, 0);
        wo2Var.n = 1;
        wo2Var.c(am.M(10.0f));
        valueOf.setSpan(wo2Var, valueOf.length() - 1, valueOf.length(), 33);
        textView.setText(valueOf);
        boolean z = jh6.a0;
        if (z) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        int i12 = i5 | 48;
        int i13 = 76;
        if (z) {
            i6 = 21;
        } else {
            i6 = 76;
        }
        float f = i6;
        if (z) {
            i7 = 76;
        } else {
            i7 = 21;
        }
        frameLayout.addView(kuaVar, b1f.d(-1, -2.0f, i12, f, 0.0f, i7, 0.0f));
        boolean z2 = jh6.a0;
        if (z2) {
            i8 = 5;
        } else {
            i8 = 3;
        }
        int i14 = i8 | 48;
        if (z2) {
            i9 = 21;
        } else {
            i9 = 76;
        }
        float f2 = i9;
        if (!z2) {
            i13 = 21;
        }
        frameLayout.addView(textView, b1f.d(-1, -2.0f, i14, f2, 24.0f, i13, 0.0f));
        if (jh6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        frameLayout.addView(hc6Var, b1f.d(-2, -2.0f, i10 | 48, 24.0f, 57.0f, 24.0f, 1.0f));
        if (rjc.B(user)) {
            zc0Var.p = 0.8f;
            zc0Var.f(12);
            r5 = 0;
            lf0Var.n(null, null, zc0Var, user);
        } else {
            r5 = 0;
            zc0Var.p = 1.0f;
            eVar.getCurrentAccount();
            zc0Var.q(user);
            lf0Var.g(user, zc0Var);
        }
        alertDialog$Builder.j(jh6.M0(2131744491, r5), new ne(runnable, (byte) 0));
        alertDialog$Builder.g(jh6.M0(2131752564, r5), r5);
        eVar.showDialog(ceVar, false, new oe(runnable2, (byte) 0));
        hc6Var.setText(am.Q2(jh6.M0(2131752871, r5), -1, 0, new pe(ceVar, context, (byte) 0), r5));
    }

    public static void n0(e eVar, String str, boolean z, boolean z2) {
        o0(eVar, str, z, true, z2, false, null, null, null);
    }

    public static xhd o(Activity activity, sk7 sk7Var, ewb ewbVar) {
        if (activity == null) {
            return null;
        }
        xhd xhdVar = new xhd(activity, ewbVar);
        ((vy0) xhdVar.a).u0 = false;
        ox7 ox7Var = new ox7(activity, ewbVar);
        ox7Var.setTextOffset(am.M(10.0f));
        ox7Var.setItemCount(5);
        ox7 ox7Var2 = new ox7(activity, ewbVar);
        ox7Var2.setItemCount(5);
        ox7Var2.setTextOffset(-am.M(10.0f));
        ox7 ox7Var3 = new ox7(activity, ewbVar);
        ox7Var3.setItemCount(5);
        ox7Var3.setTextOffset(-am.M(24.0f));
        ti tiVar = new ti(activity, ox7Var, ox7Var2, ox7Var3, (byte) 6);
        tiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        tiVar.addView(frameLayout, b1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(activity);
        textView.setText(jh6.M0(2131752091, null));
        ah4.w(textView, jwb.j5, ewbVar, 1, 20.0f);
        frameLayout.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 10));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        tiVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        System.currentTimeMillis();
        zb zbVar = new zb(activity, (byte) 7);
        linearLayout.addView(ox7Var, b1f.l(0.25f, 0, 270));
        ox7Var.setMinValue(1);
        ox7Var.setMaxValue(31);
        ox7Var.setWrapSelectorWheel(false);
        ox7Var.setFormatter(new ug((byte) 11));
        kg kgVar = new kg(ox7Var, ox7Var2, ox7Var3, (byte) 2);
        ox7Var.setOnValueChangedListener(kgVar);
        ox7Var2.setMinValue(0);
        ox7Var2.setMaxValue(11);
        ox7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(ox7Var2, b1f.l(0.5f, 0, 270));
        ox7Var2.setFormatter(new ug((byte) 12));
        ox7Var2.setOnValueChangedListener(kgVar);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(1);
        ox7Var3.setMinValue(i);
        ox7Var3.setMaxValue(i2);
        ox7Var3.setWrapSelectorWheel(false);
        ox7Var3.setFormatter(new ug((byte) 13));
        linearLayout.addView(ox7Var3, b1f.l(0.25f, 0, 270));
        ox7Var3.setOnValueChangedListener(kgVar);
        ox7Var.setValue(31);
        ox7Var2.setValue(12);
        ox7Var3.setValue(i2);
        b(ox7Var, ox7Var2, ox7Var3);
        zbVar.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        zbVar.setGravity(17);
        hxb.X(zbVar, jwb.Hi, ewbVar);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setTypeface(am.o());
        zbVar.setText(jh6.M0(2131748795, null));
        int M = am.M(8.0f);
        int i3 = jwb.Di;
        int w0 = jwb.w0(i3, ewbVar);
        int i4 = jwb.Fi;
        int w02 = jwb.w0(i4, ewbVar);
        pg0 i0 = jwb.i0(M, M, M, M, w0, w02, w02);
        dxb M2 = hxb.M(i3);
        dxb M3 = hxb.M(i4);
        zbVar.setBackground(i0);
        hxb.j(zbVar, i0, M2, M3, ewbVar);
        tiVar.addView(zbVar, b1f.t(-1, 48, 83, 16, 15, 16, 16));
        zbVar.setOnClickListener(new qg(ox7Var, ox7Var2, ox7Var3, calendar, sk7Var, xhdVar, (byte) 2));
        ((vy0) xhdVar.a).N = tiVar;
        return xhdVar;
    }

    public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, u11 u11Var, TLRPC.WebPage webPage, ewb ewbVar) {
        long j;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (eVar instanceof hw1) {
                j = ((hw1) eVar).y8;
            } else {
                j = 0;
            }
            m0(eVar.getParentActivity(), str, z, z2, z3, z4, j, u11Var, webPage, ewbVar);
        }
    }

    public static void p(e eVar, TLRPC.User user, boolean z) {
        String M0;
        String a0;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (eVar.getParentActivity() != null && user != null && !rjc.z(user) && djc.h(eVar.getCurrentAccount()).e() != user.id) {
            eVar.getCurrentAccount();
            Activity parentActivity = eVar.getParentActivity();
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            if (z) {
                M0 = jh6.M0(2131743183, null);
                a0 = jh6.a0("VideoCallAlert", null, 2131743184, rjc.r(user));
            } else {
                M0 = jh6.M0(2131752606, null);
                a0 = jh6.a0("CallAlert", null, 2131752607, rjc.r(user));
            }
            TextView textView = new TextView(parentActivity);
            ru7.i(textView);
            hxb.X(textView, jwb.j5, null);
            textView.setTextSize(1, 16.0f);
            int i6 = 3;
            if (jh6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(am.V2(a0));
            zc0 zc0Var = new zc0((ewb) null);
            zc0Var.s(am.M(12.0f));
            zc0Var.p = 1.0f;
            eVar.getCurrentAccount();
            zc0Var.q(user);
            lf0 lf0Var = new lf0(parentActivity);
            lf0Var.setRoundRadius(am.M(20.0f));
            lf0Var.g(user, zc0Var);
            if (jh6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            frameLayout.addView(lf0Var, b1f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            ah4.w(textView2, jwb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            if (jh6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(M0);
            boolean z2 = jh6.a0;
            if (z2) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            int i7 = i4 | 48;
            int i8 = 76;
            if (z2) {
                i5 = 21;
            } else {
                i5 = 76;
            }
            float f = i5;
            if (!z2) {
                i8 = 21;
            }
            frameLayout.addView(textView2, b1f.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
            if (jh6.a0) {
                i6 = 5;
            }
            frameLayout.addView(textView, b1f.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(jh6.M0(2131752609, null), new uh(eVar, user, z, (byte) 0));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            eVar.showDialog(alertDialog$Builder.a);
        }
    }

    public static void p0(Activity activity, int i, Runnable runnable, boolean z, ewb ewbVar) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = li7.s1(i).i3;
        if ((i2 & 1) != 0) {
            j10.s(null, 2131748413, arrayList, 0, arrayList2);
        }
        if ((i2 & 2) != 0) {
            j10.s(null, 2131748415, arrayList, 1, arrayList2);
        }
        if ((i2 & 4) != 0) {
            j10.s(null, 2131748411, arrayList, 3, arrayList2);
        }
        arrayList.add(jh6.M0(2131748414, null));
        arrayList2.add(2);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, activity);
        alertDialog$Builder.a.S = jh6.M0(2131748412, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ha9 ha9Var = new ha9(activity, ewbVar);
            ha9Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
            ha9Var.setTag(Integer.valueOf(i3));
            a(ha9Var, jwb.g7, jwb.E5, null);
            CharSequence charSequence = (CharSequence) arrayList.get(i3);
            if (uma.k0 == ((Integer) arrayList2.get(i3)).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            ha9Var.b(charSequence, z2);
            int i4 = jwb.i6;
            pg0 f0 = jwb.f0(jwb.x0(null, i4, false), 2, -1);
            dxb M = hxb.M(i4);
            ha9Var.setBackground(f0);
            hxb.j(ha9Var, f0, null, M, null);
            linearLayout.addView(ha9Var);
            ha9Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, (byte) 2));
        }
        if (!z) {
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        }
        ce o = alertDialog$Builder.o();
        if (z) {
            o.setCanceledOnTouchOutside(false);
        }
    }

    public static void q(org.telegram.ui.ActionBar.e r32, int r33, org.telegram.tgnet.TLRPC.User r34, org.telegram.tgnet.TLRPC.Chat r35, boolean r36, defpackage.qk7 r37, defpackage.ewb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck.q(org.telegram.ui.ActionBar.e, int, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, qk7, ewb):void");
    }

    public static void q0(int i, ewb ewbVar, e eVar) {
        if (i != 0 && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, eVar.getParentActivity());
            String M0 = jh6.M0(2131743490, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            if (i == 1) {
                ceVar.U = jh6.M0(2131751046, null);
            } else if (i == 2) {
                ceVar.U = jh6.M0(2131751058, null);
            } else if (i == 3) {
                ceVar.U = jh6.M0(2131751052, null);
            } else if (i == 4) {
                ceVar.U = jh6.M0(2131751045, null);
            } else if (i == 5) {
                ceVar.U = jh6.M0(2131751057, null);
            } else if (i == 6) {
                ceVar.U = jh6.M0(2131751051, null);
            } else if (i == 7) {
                ceVar.U = jh6.M0(2131751049, null);
            } else if (i == 8) {
                ceVar.U = jh6.M0(2131751050, null);
            } else if (i == 9) {
                ceVar.U = jh6.M0(2131751041, null);
            } else if (i == 10) {
                ceVar.U = jh6.M0(2131751053, null);
            } else if (i == 11) {
                ceVar.U = jh6.M0(2131751042, null);
            } else if (i == 12) {
                ceVar.U = jh6.M0(2131751054, null);
            } else if (i == 13) {
                ceVar.U = jh6.M0(2131751039, null);
            } else if (i == 14) {
                ceVar.U = jh6.M0(2131751040, null);
            } else if (i == 15) {
                ceVar.U = jh6.M0(2131751047, null);
            } else if (i == 16) {
                ceVar.U = jh6.M0(2131751048, null);
            } else if (i == 17) {
                ceVar.U = jh6.M0(2131751059, null);
            } else if (i == 18) {
                ceVar.U = jh6.M0(2131751060, null);
            } else if (i == 19) {
                ceVar.U = jh6.M0(2131751055, null);
            } else if (i == 20) {
                ceVar.U = jh6.M0(2131751056, null);
            } else if (i == 21) {
                ceVar.U = jh6.M0(2131751043, null);
            } else if (i == 22) {
                ceVar.U = jh6.M0(2131751044, null);
            }
            alertDialog$Builder.j(jh6.M0(2131747489, null), null);
            eVar.showDialog(ceVar, true, null);
        }
    }

    public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, qk7 qk7Var) {
        ewb ewbVar;
        if (eVar != null) {
            ewbVar = eVar.getResourceProvider();
        } else {
            ewbVar = null;
        }
        s(eVar, z, false, chat, user, z2, z3, z4, z5, qk7Var, ewbVar);
    }

    public static ce r0(e eVar, String str, String str2, ewb ewbVar) {
        if (eVar == null) {
            eVar = LaunchActivity.S();
        }
        if (str2 != null && eVar != null && eVar.getParentActivity() != null) {
            ce ceVar = L(eVar.getParentActivity(), str, str2, null, null, ewbVar).a;
            eVar.showDialog(ceVar);
            return ceVar;
        }
        return null;
    }

    public static void s(final org.telegram.ui.ActionBar.e r44, final boolean r45, final boolean r46, final org.telegram.tgnet.TLRPC.Chat r47, final org.telegram.tgnet.TLRPC.User r48, final boolean r49, final boolean r50, boolean r51, final boolean r52, final defpackage.qk7 r53, final defpackage.ewb r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck.s(org.telegram.ui.ActionBar.e, boolean, boolean, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User, boolean, boolean, boolean, boolean, qk7, ewb):void");
    }

    public static ce s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
        TextView textView;
        ce M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
        eVar.showDialog(M);
        if (z && (textView = (TextView) M.d(-1)) != null) {
            hxb.X(textView, jwb.q7, null);
        }
        return M;
    }

    public static ce t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, ewb ewbVar) {
        int i2;
        boolean z;
        SharedPreferences sharedPreferences = li7.s1(djc.t0).Z3;
        final String p = pw7.p(j, j2, false);
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            if (sharedPreferences.contains("color_" + p)) {
                i2 = xz6.g("color_", p, sharedPreferences, -16776961);
            } else if (fi3.y(j)) {
                i2 = sharedPreferences.getInt("GroupLed", -16776961);
            } else {
                i2 = sharedPreferences.getInt("MessagesLed", -16776961);
            }
        } else if (i == 1) {
            i2 = sharedPreferences.getInt("MessagesLed", -16776961);
        } else if (i == 0) {
            i2 = sharedPreferences.getInt("GroupLed", -16776961);
        } else if (i == 3) {
            i2 = sharedPreferences.getInt("StoriesLed", -16776961);
        } else if (i != 5 && i != 4) {
            i2 = sharedPreferences.getInt("ChannelLed", -16776961);
        } else {
            i2 = sharedPreferences.getInt("ReactionsLed", -16776961);
        }
        LinearLayout l = ku2.l(activity, 1);
        String[] strArr = {jh6.M0(2131751971, null), jh6.M0(2131751976, null), jh6.M0(2131751965, null), jh6.M0(2131751977, null), jh6.M0(2131751978, null), jh6.M0(2131751979, null), jh6.M0(2131751967, null), jh6.M0(2131751972, null), jh6.M0(2131751966, null)};
        final int[] iArr = {i2};
        for (int i4 = 0; i4 < 9; i4++) {
            ha9 ha9Var = new ha9(activity, ewbVar);
            ha9Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
            ha9Var.setTag(Integer.valueOf(i4));
            int i5 = htb.e[i4];
            ha9Var.a(i5, i5);
            String str = strArr[i4];
            if (i2 == htb.f[i4]) {
                z = true;
            } else {
                z = false;
            }
            ha9Var.b(str, z);
            l.addView(ha9Var);
            ha9Var.setOnClickListener(new gg(l, iArr));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, activity);
        String M0 = jh6.M0(2131748716, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(jh6.M0(2131745200, null), new ud() {
            @Override
            public final void p(ce ceVar2, int i6) {
                SharedPreferences.Editor edit = li7.s1(djc.t0).Z3.edit();
                long j3 = j;
                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                int[] iArr2 = iArr;
                if (i7 != 0) {
                    edit.putInt(j10.i("color_", p), iArr2[0]);
                    pw7.n(djc.t0).f(j3, j2);
                } else {
                    int i8 = i;
                    if (i8 == 1) {
                        edit.putInt("MessagesLed", iArr2[0]);
                    } else if (i8 == 0) {
                        edit.putInt("GroupLed", iArr2[0]);
                    } else if (i8 == 3) {
                        edit.putInt("StoriesLed", iArr2[0]);
                    } else if (i8 != 5 && i8 != 4) {
                        edit.putInt("ChannelLed", iArr2[0]);
                    } else {
                        edit.putInt("ReactionLed", iArr2[0]);
                    }
                    pw7.n(djc.t0).g(i8);
                }
                edit.commit();
                runnable.run();
            }
        });
        alertDialog$Builder.h(jh6.M0(2131748715, null), new eg(j, i, runnable, (byte) 1));
        if (i3 != 0) {
            alertDialog$Builder.g(jh6.M0(2131751559, null), new o(p, runnable, (byte) 5));
        }
        return ceVar;
    }

    public static void t0(String str, e eVar) {
        Context context;
        if (str == null) {
            return;
        }
        if (eVar != null && eVar.getParentActivity() != null) {
            context = eVar.getParentActivity();
        } else {
            context = a.b;
        }
        Toast.makeText(context, str, 1).show();
    }

    public static void u(e eVar, String str, String str2, String str3) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        String M0 = jh6.M0(2131751747, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.a0("ContactNotRegistered", null, 2131751748, px2.m(0, str, str2));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(jh6.M0(2131748904, null), new tf((byte) 0, str3, eVar));
        eVar.showDialog(ceVar);
    }

    public static ce u0(Context context, String str, boolean z) {
        if (context == null || str == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = jh6.M0(2131689472, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = str;
        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
        if (z) {
            alertDialog$Builder.g(jh6.M0(2131743395, null), new jh(context, (byte) 1));
        }
        return alertDialog$Builder.o();
    }

    public static AlertDialog$Builder v(Activity activity, final sk7 sk7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        int i = jwb.L5;
        alertDialog$Builder.l(2131624121, 72, jwb.x0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.a.U = am.V2(jh6.M0(2131751733, null));
        alertDialog$Builder.j(jh6.M0(2131751732, null), new ud() {
            @Override
            public final void p(ce ceVar, int i2) {
                byte b = r2;
                sk7 sk7Var2 = sk7Var;
                switch (b) {
                    case 0:
                        sk7Var2.a(1);
                        return;
                    default:
                        sk7Var2.a(0);
                        return;
                }
            }
        });
        alertDialog$Builder.g(jh6.M0(2131751731, null), new ud() {
            @Override
            public final void p(ce ceVar, int i2) {
                byte b = r2;
                sk7 sk7Var2 = sk7Var;
                switch (b) {
                    case 0:
                        sk7Var2.a(1);
                        return;
                    default:
                        sk7Var2.a(0);
                        return;
                }
            }
        });
        return alertDialog$Builder;
    }

    public static void v0(ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, ox7Var2.getValue());
        calendar.set(1, ox7Var3.getValue());
        ox7Var.setMinValue(1);
        ox7Var.setMaxValue(calendar.getActualMaximum(5));
    }

    public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, vf vfVar) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        final ox7 ox7Var = new ox7(context, null);
        final ox7 ox7Var2 = new ox7(context, null);
        final ox7 ox7Var3 = new ox7(context, null);
        linearLayout.addView(ox7Var2, b1f.l(0.3f, 0, -2));
        ox7Var2.setOnScrollListener(new lx7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                ox7 ox7Var4 = ox7Var3;
                ox7 ox7Var5 = ox7Var;
                ox7 ox7Var6 = ox7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            ck.d(ox7Var6, ox7Var5, ox7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            ck.d(ox7Var6, ox7Var5, ox7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            ck.d(ox7Var6, ox7Var5, ox7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        ox7Var.setMinValue(0);
        ox7Var.setMaxValue(11);
        linearLayout.addView(ox7Var, b1f.l(0.3f, 0, -2));
        ox7Var.setFormatter(new e((byte) 22));
        ox7Var.setOnValueChangedListener(new kg(ox7Var2, ox7Var, ox7Var3, (byte) 0));
        ox7Var.setOnScrollListener(new lx7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                ox7 ox7Var4 = ox7Var3;
                ox7 ox7Var5 = ox7Var;
                ox7 ox7Var6 = ox7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            ck.d(ox7Var6, ox7Var5, ox7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            ck.d(ox7Var6, ox7Var5, ox7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            ck.d(ox7Var6, ox7Var5, ox7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        ox7Var3.setMinValue(i + i7);
        ox7Var3.setMaxValue(i2 + i7);
        ox7Var3.setValue(i7 + i3);
        linearLayout.addView(ox7Var3, b1f.l(0.4f, 0, -2));
        ox7Var3.setOnValueChangedListener(new kg(ox7Var2, ox7Var, ox7Var3, (byte) 1));
        ox7Var3.setOnScrollListener(new lx7() {
            @Override
            public final void b(int i72) {
                byte b = r5;
                ox7 ox7Var4 = ox7Var3;
                ox7 ox7Var5 = ox7Var;
                ox7 ox7Var6 = ox7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i72 == 0) {
                            ck.d(ox7Var6, ox7Var5, ox7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i72 == 0) {
                            ck.d(ox7Var6, ox7Var5, ox7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i72 == 0) {
                            ck.d(ox7Var6, ox7Var5, ox7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        v0(ox7Var2, ox7Var, ox7Var3);
        if (z) {
            d(ox7Var2, ox7Var, ox7Var3);
        }
        if (i4 != -1) {
            ox7Var2.setValue(i4);
            ox7Var.setValue(i5);
            ox7Var3.setValue(i6);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(jh6.M0(2131745200, null), new lg(z, ox7Var2, ox7Var, ox7Var3, vfVar));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        return alertDialog$Builder;
    }

    public static void x(Context context, String str, String str2, long j, ak akVar) {
        if (context == null) {
            return;
        }
        int x0 = jwb.x0(null, jwb.j5, false);
        int x02 = jwb.x0(null, jwb.h5, false);
        jwb.x0(null, jwb.yj, false);
        jwb.x0(null, jwb.Cj, false);
        jwb.x0(null, jwb.E8, false);
        jwb.x0(null, jwb.G8, false);
        jwb.x0(null, jwb.i6, false);
        int x03 = jwb.x0(null, jwb.Hi, false);
        int x04 = jwb.x0(null, jwb.Di, false);
        int x05 = jwb.x0(null, jwb.Fi, false);
        xhd xhdVar = new xhd(context, null);
        ((vy0) xhdVar.a).u0 = false;
        ox7 ox7Var = new ox7(context, null);
        ox7Var.setTextColor(x0);
        ox7Var.setTextOffset(am.M(10.0f));
        ox7Var.setItemCount(5);
        ox7 ox7Var2 = new ox7(context, null);
        ox7Var2.setItemCount(5);
        ox7Var2.setTextColor(x0);
        ox7Var2.setTextOffset(-am.M(10.0f));
        ox7 ox7Var3 = new ox7(context, null);
        ox7Var3.setItemCount(5);
        ox7Var3.setTextColor(x0);
        ox7Var3.setTextOffset(-am.M(34.0f));
        ox7 ox7Var4 = ox7Var;
        ti tiVar = new ti(context, ox7Var4, ox7Var2, ox7Var3, (byte) 2);
        tiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        tiVar.addView(frameLayout, b1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(x0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        frameLayout.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        tiVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        zb zbVar = new zb(context, (byte) 2);
        linearLayout.addView(ox7Var4, b1f.l(0.5f, 0, 270));
        ox7Var4.setMinValue(0);
        ox7Var4.setMaxValue(365);
        ox7Var4.setWrapSelectorWheel(false);
        ox7Var4.setFormatter(new e((byte) 25));
        bf bfVar = new bf(ox7Var4, ox7Var2, ox7Var3, (byte) 1);
        ox7Var4.setOnValueChangedListener(bfVar);
        ox7Var2.setMinValue(0);
        ox7Var2.setMaxValue(23);
        linearLayout.addView(ox7Var2, b1f.l(0.2f, 0, 270));
        ox7Var2.setFormatter(new e((byte) 26));
        ox7Var2.setOnValueChangedListener(bfVar);
        ox7Var3.setMinValue(0);
        ox7Var3.setMaxValue(59);
        ox7Var3.setValue(0);
        ox7Var3.setFormatter(new e((byte) 27));
        linearLayout.addView(ox7Var3, b1f.l(0.3f, 0, 270));
        ox7Var3.setOnValueChangedListener(bfVar);
        if (j > 0 && j != 2147483646) {
            long j2 = j * 1000;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                ox7Var3.setValue(calendar.get(12));
                ox7Var2.setValue(calendar.get(11));
                ox7Var4 = ox7Var4;
                ox7Var4.setValue(timeInMillis);
            } else {
                ox7Var4 = ox7Var4;
            }
        }
        g(null, null, 0L, 0L, 0, ox7Var4, ox7Var2, ox7Var3);
        zbVar.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        zbVar.setGravity(17);
        zbVar.setTextColor(x03);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setTypeface(am.o());
        int M = am.M(8.0f);
        zbVar.setBackgroundDrawable(jwb.i0(M, M, M, M, x04, x05, x05));
        zbVar.setText(str2);
        tiVar.addView(zbVar, b1f.t(-1, 48, 83, 16, 15, 16, 16));
        zbVar.setOnClickListener(new qg(ox7Var4, ox7Var2, ox7Var3, calendar, akVar, xhdVar, (byte) 0));
        vy0 vy0Var = (vy0) xhdVar.a;
        vy0Var.N = tiVar;
        vy0Var.show();
        vy0Var.o0(x02);
        vy0Var.G(x02);
    }

    public static void y(final org.telegram.ui.ActionBar.e r44, final org.telegram.tgnet.TLRPC.User r45, final org.telegram.tgnet.TLRPC.Chat r46, final org.telegram.tgnet.TLRPC.EncryptedChat r47, final org.telegram.tgnet.TLRPC.ChatFull r48, final long r49, final defpackage.ca7 r51, final android.util.SparseArray[] r52, final defpackage.x97 r53, final int r54, final int r55, org.telegram.tgnet.TLRPC.ChannelParticipant[] r56, final java.lang.Runnable r57, final defpackage.pn1 r58, final defpackage.ewb r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck.y(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, org.telegram.tgnet.TLRPC$ChatFull, long, ca7, android.util.SparseArray[], x97, int, int, org.telegram.tgnet.TLRPC$ChannelParticipant[], java.lang.Runnable, pn1, ewb):void");
    }

    public static ce z(LaunchActivity launchActivity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
        String M0 = jh6.M0(2131748444, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131748445, null);
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(jh6.M0(2131748447, null), new je(launchActivity, (byte) 2));
        return ceVar;
    }
}
