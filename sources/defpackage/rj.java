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
public abstract class rj {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static qd A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder U2 = pl.U2(qf6.M0(2131747018, null));
        qd qdVar = alertDialog$Builder.a;
        qdVar.U = U2;
        int i = wtb.L5;
        alertDialog$Builder.l(2131624122, 72, wtb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(qf6.M0(2131747014, null), new we(activity, (byte) 0));
        alertDialog$Builder.g(qf6.M0(2131751729, null), null);
        return qdVar;
    }

    public static qd B(Activity activity, boolean z, TLRPC.User user, ij7 ij7Var, stb stbVar) {
        int i;
        int i2;
        int w0;
        boolean z2;
        int[] iArr = new int[1];
        String[] strArr = {qf6.M0(2131745329, null), qf6.M0(2131745328, null), qf6.M0(2131745327, null), qf6.M0(2131745326, null)};
        LinearLayout l = zt2.l(activity, 1);
        l.setPadding(0, 0, 0, pl.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(qf6.M0(2131748587, null));
        } else if (user != null) {
            textView.setText(qf6.a0(null, null, 2131748584, mhc.k(user, true)));
        } else {
            textView.setText(qf6.M0(2131748585, null));
        }
        uub.X(textView, wtb.j5, stbVar);
        textView.setTextSize(1, 16.0f);
        int i3 = 3;
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (qf6.a0) {
            i3 = 5;
        }
        int i4 = i3 | 48;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        l.addView(textView, sye.t(-2, -2, i4, 24, i2, 24, 8));
        for (int i5 = 0; i5 < 4; i5++) {
            t79 t79Var = new t79(activity, stbVar);
            t79Var.d = (byte) 42;
            t79Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
            t79Var.setTag(Integer.valueOf(i5));
            a(t79Var, wtb.g7, wtb.E5, stbVar);
            String str = strArr[i5];
            if (iArr[0] == i5) {
                z2 = true;
            } else {
                z2 = false;
            }
            t79Var.b(str, z2);
            l.addView(t79Var);
            t79Var.setOnClickListener(new vf(iArr, l));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        qd qdVar = alertDialog$Builder.a;
        if (z) {
            qdVar.S = qf6.M0(2131748586, null);
        } else {
            int i6 = wtb.L5;
            if (stbVar != null) {
                w0 = stbVar.g(i6);
            } else {
                w0 = wtb.w0(null, i6, false);
            }
            qdVar.c0 = new dka(activity, 0);
            qdVar.d0 = w0;
            qdVar.e0 = -1;
            if (stbVar == null) {
                alertDialog$Builder.m(i6, null);
            }
        }
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(qf6.M0(2131745171, null), new o(iArr, ij7Var, (byte) 7));
        alertDialog$Builder.h(qf6.M0(2131752562, null), null);
        return qdVar;
    }

    public static ly0 C(final long j, final long j2, final stb stbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        ly0 i = op8.i(eVar.getParentActivity(), false, 1, stbVar);
        i.O = qf6.M0(2131747638, null);
        i.P = true;
        CharSequence[] charSequenceArr = {qf6.a0("MuteFor", null, 2131748055, qf6.G(1, "Hours", new Object[0])), qf6.a0("MuteFor", null, 2131748055, qf6.G(8, "Hours", new Object[0])), qf6.a0("MuteFor", null, 2131748055, qf6.G(2, "Days", new Object[0])), qf6.M0(2131748056, null)};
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
                fu7.n(ygc.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (c41.a(eVar2)) {
                    c41.z(eVar2, i3, 0, stbVar).j();
                }
            }
        };
        i.L = charSequenceArr;
        i.K = onClickListener;
        return i;
    }

    public static void D(Context context, stb stbVar, pj pjVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = wtb.j5;
        if (stbVar != null) {
            w0 = stbVar.g(i);
            w02 = stbVar.g(wtb.h5);
            stbVar.g(wtb.Aj);
            stbVar.g(wtb.Ej);
            stbVar.g(wtb.E8);
            stbVar.g(wtb.G8);
            stbVar.g(wtb.i6);
            w03 = stbVar.g(wtb.Ji);
            w04 = stbVar.g(wtb.Fi);
            w05 = stbVar.g(wtb.Hi);
        } else {
            w0 = wtb.w0(null, i, false);
            w02 = wtb.w0(null, wtb.h5, false);
            wtb.w0(null, wtb.Aj, false);
            wtb.w0(null, wtb.Ej, false);
            wtb.w0(null, wtb.E8, false);
            wtb.w0(null, wtb.G8, false);
            wtb.w0(null, wtb.i6, false);
            w03 = wtb.w0(null, wtb.Ji, false);
            w04 = wtb.w0(null, wtb.Fi, false);
            w05 = wtb.w0(null, wtb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        rfd rfdVar = new rfd(context, stbVar);
        ((ly0) rfdVar.a).u0 = false;
        int[] iArr = {30, 60, 120, 180, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        ej ejVar = new ej(context, stbVar, iArr);
        ejVar.setMinValue(0);
        ejVar.setMaxValue(20);
        ejVar.setTextColor(w0);
        ejVar.setValue(0);
        ejVar.setFormatter(new xg(iArr, (byte) 1));
        zi ziVar = new zi(context, ejVar, (byte) 1);
        ziVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ziVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(qf6.M0(2131748053, null));
        textView.setTextColor(w0);
        zt2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ziVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        xb xbVar = new xb(context, (byte) 6);
        linearLayout.addView(ejVar, sye.l(1.0f, 0, 270));
        ejVar.setOnValueChangedListener(new jg((byte) 18));
        xbVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(pl.o());
        int M = pl.M(8.0f);
        xbVar.setBackgroundDrawable(wtb.i0(M, M, M, M, i2, i3, i3));
        xbVar.setText(qf6.M0(2131753851, null));
        ziVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
        xbVar.setOnClickListener(new kg(iArr, ejVar, pjVar, rfdVar, (byte) 2));
        ly0 ly0Var = (ly0) rfdVar.a;
        ly0Var.N = ziVar;
        ly0Var.show();
        ly0Var.o0(w02);
        ly0Var.H(w02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = str;
        HashMap hashMap = new HashMap();
        int i = wtb.L5;
        hashMap.put("info1", Integer.valueOf(wtb.w0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(wtb.w0(null, i, false)));
        alertDialog$Builder.l(2131624110, 52, wtb.w0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        qdVar.X = true;
        alertDialog$Builder.j(qf6.M0(2131751998, null), null);
        qdVar.U = str2;
        return alertDialog$Builder;
    }

    public static qd F(Activity activity, long j, final long j2, int i, final Runnable runnable, stb stbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        boolean z;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = ah7.s1(ygc.t0).Z3;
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
            charSequenceArr = new String[]{qf6.M0(2131747594, null), qf6.M0(2131747596, null), qf6.M0(2131747595, null), qf6.M0(2131747597, null), qf6.M0(2131747593, null)};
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
                charSequenceArr2[0] = qf6.M0(2131747596, null);
                charSequenceArr2[1] = qf6.M0(2131747595, null);
                charSequenceArr2[c] = qf6.M0(2131747597, null);
                charSequenceArr2[3] = qf6.M0(2131747593, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = qf6.M0(2131747596, null);
            charSequenceArr22[1] = qf6.M0(2131747595, null);
            charSequenceArr22[c] = qf6.M0(2131747597, null);
            charSequenceArr22[3] = qf6.M0(2131747593, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout l = zt2.l(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, stbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            t79 t79Var = new t79(activity, stbVar);
            t79Var.setPadding(pl.M(4.0f), i7, pl.M(4.0f), i7);
            t79Var.setTag(Integer.valueOf(i8));
            a(t79Var, wtb.g7, wtb.E5, stbVar);
            CharSequence charSequence = charSequenceArr[i8];
            if (iArr[i7] == i8) {
                z = 1;
            } else {
                z = i7;
            }
            t79Var.b(charSequence, z);
            l.addView(t79Var);
            t79Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int i9;
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i10 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ah7.s1(ygc.t0).Z3.edit();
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
                        fu7.n(ygc.t0).f(j4, j2);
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
                        fu7.n(ygc.t0).g(i13);
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i8++;
            j3 = j;
            i4 = i;
            i7 = i7;
        }
        String M0 = qf6.M0(2131747620, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(qf6.M0(2131752562, null), null);
        return qdVar;
    }

    public static void G(int i, long j, x73 x73Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            vg vgVar = new vg(i, j, x73Var, context, photo);
            ly0 ly0Var = new ly0(1, (stb) x73Var, context, true);
            ly0Var.F();
            ly0Var.O = qf6.M0(2131745924, null);
            ly0Var.P = true;
            wg wgVar = new wg(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, x73Var, vgVar, (byte) 0);
            ly0Var.L = new CharSequence[]{qf6.M0(2131745933, null), qf6.M0(2131745939, null), qf6.M0(2131745932, null), qf6.M0(2131745941, null), qf6.M0(2131745938, null), qf6.M0(2131745936, null), qf6.M0(2131745935, null), qf6.M0(2131745937, null)};
            ly0Var.M = new int[]{2131232103, 2131232343, 2131232346, 2131232076, 2131232342, 2131232345, 2131232347, 2131232344};
            ly0Var.K = wgVar;
            ly0Var.show();
        }
    }

    public static rfd H(final Context context, final long j, long j2, int i, boolean z, final pj pjVar, Runnable runnable, oj ojVar, stb stbVar) {
        int i2;
        ViewGroup viewGroup;
        Context context2;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        boolean[] zArr;
        fv7 fv7Var;
        long j3;
        int i3;
        r7 r7Var;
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
        r7 r7Var2;
        TextView textView2;
        TextView textView3;
        dd7 dd7Var;
        ly0 ly0Var;
        final r7 r7Var3;
        int i6;
        View view;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        int i7;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = ygc.h(ygc.t0).e();
        final rfd rfdVar = new rfd(context, stbVar);
        ((ly0) rfdVar.a).u0 = false;
        fv7 fv7Var2 = new fv7(context, stbVar);
        int i8 = ojVar.a;
        int i9 = ojVar.c;
        int i10 = ojVar.b;
        fv7Var2.setTextColor(i8);
        fv7Var2.setTextOffset(pl.M(10.0f));
        fv7Var2.setItemCount(5);
        final ?? fv7Var3 = new fv7(context, stbVar);
        fv7Var3.setWrapSelectorWheel(true);
        fv7Var3.setAllItemsCount(24);
        fv7Var3.setItemCount(5);
        fv7Var3.setTextColor(i8);
        fv7Var3.setTextOffset(-pl.M(10.0f));
        final ?? fv7Var4 = new fv7(context, stbVar);
        fv7Var4.setWrapSelectorWheel(true);
        fv7Var4.setAllItemsCount(60);
        fv7Var4.setItemCount(5);
        fv7Var4.setTextColor(i8);
        fv7Var4.setTextOffset(-pl.M(34.0f));
        ?? frameLayout3 = new FrameLayout(context);
        ?? iiVar = new ii(context, fv7Var2, fv7Var3, fv7Var4, (byte) 1);
        iiVar.setClipToPadding(false);
        iiVar.setClipChildren(false);
        iiVar.setOrientation(1);
        frameLayout3.addView(iiVar, sye.c(-1.0f, -1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout3.addView(frameLayout4, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        FrameLayout frameLayout5 = new FrameLayout(context);
        iiVar.addView(frameLayout5, sye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView4 = new TextView(context);
        if (j == e) {
            i2 = 0;
            textView4.setText(qf6.M0(2131745226, null));
        } else {
            i2 = 0;
            textView4.setText(qf6.M0(2131745571, null));
        }
        textView4.setTextColor(i8);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(pl.o());
        frameLayout5.addView(textView4, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView4.setOnTouchListener(new p8((byte) 12));
        boolean[] zArr4 = new boolean[1];
        zArr4[i2] = true;
        if (!vh3.D(j) || j == e || (X1 = ah7.s1(ygc.t0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            viewGroup = iiVar;
            context2 = context;
            frameLayout = frameLayout5;
            frameLayout2 = frameLayout4;
            zArr = zArr4;
            fv7Var = fv7Var2;
            j3 = e;
            i3 = -1;
            r7Var = null;
        } else {
            String k = mhc.k(X1, true);
            if (k.length() > 10) {
                i7 = i2;
                k = k.substring(i7, 10).concat("…");
            } else {
                i7 = i2;
            }
            String str = k;
            frameLayout2 = frameLayout4;
            zArr = zArr4;
            viewGroup = iiVar;
            fv7Var = fv7Var2;
            j3 = e;
            i3 = -1;
            r7 r7Var4 = new r7(context, null, 0, ojVar.a, false, stbVar);
            context2 = context;
            r7Var4.setLongClickEnabled(i7);
            r7Var4.setSubMenuOpenSide(2);
            r7Var4.setIcon(2131231250);
            r7Var4.setBackground(wtb.f0(i9, 1, -1));
            frameLayout = frameLayout5;
            frameLayout.addView(r7Var4, sye.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            r7Var4.g(1, qf6.a0(null, null, 2131745562, str));
            r7Var4.setContentDescription(qf6.M0(2131754834, null));
            r7Var = r7Var4;
        }
        if (r7Var != null) {
            r7Var.setOnClickListener(new t(r7Var, ojVar, (byte) 13));
            zArr2 = zArr;
            r7Var.setDelegate(new qe(pjVar, zArr2, rfdVar, (byte) 0));
        } else {
            zArr2 = zArr;
        }
        ?? imageView = new ImageView(context2);
        final l79 l79Var = new l79(2131624111, pl.M(24.0f), pl.M(24.0f), true, null);
        l79Var.F(true);
        l79Var.h = true;
        l79Var.start();
        l79Var.I(40);
        l79Var.L(40);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(l79Var);
        imageView.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(wtb.f0(i9, 1, i3));
        frameLayout.addView(imageView, sye.d(40, 40.0f, 53, 0.0f, 8.0f, (r7Var != null ? 42 : 0) + 8, 0.0f));
        ?? linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ViewGroup viewGroup3 = viewGroup;
        viewGroup3.addView((View) linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        final xb xbVar = new xb(context2, (byte) 1);
        linearLayout.addView(fv7Var, sye.l(0.5f, 0, 270));
        fv7Var.setMinValue(0);
        fv7Var.setMaxValue(365);
        fv7Var.setWrapSelectorWheel(false);
        fv7Var.setFormatter(new e((byte) 18));
        final fv7 fv7Var5 = fv7Var;
        final long j4 = j3;
        dv7 dv7Var = new dv7() {
            @Override
            public final void e(fv7 fv7Var6, int i11) {
                int i12;
                if (j4 == j) {
                    i12 = 1;
                } else {
                    i12 = 0;
                }
                rj.g(xb.this, null, 0L, 0L, i12, fv7Var5, fv7Var3, fv7Var4);
            }
        };
        fv7Var5.setOnValueChangedListener(dv7Var);
        fv7Var3.setMinValue(0);
        fv7Var3.setMaxValue(23);
        linearLayout.addView(fv7Var3, sye.l(0.2f, 0, 270));
        fv7Var3.setFormatter(new e((byte) 20));
        fv7Var3.setOnValueChangedListener(dv7Var);
        fv7Var4.setMinValue(0);
        fv7Var4.setMaxValue(59);
        fv7Var4.setValue(0);
        fv7Var4.setFormatter(new e((byte) 21));
        linearLayout.addView(fv7Var4, sye.l(0.3f, 0, 270));
        fv7Var4.setOnValueChangedListener(dv7Var);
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
                fv7Var4.setValue(calendar2.get(12));
                fv7Var3.setValue(calendar2.get(11));
                fv7Var5 = fv7Var5;
                fv7Var5.setValue(timeInMillis);
            } else {
                fv7Var5 = fv7Var5;
            }
        }
        final boolean[] zArr5 = {true};
        g(xbVar, null, 0L, 0L, j4 == j ? 1 : 0, fv7Var5, fv7Var3, fv7Var4);
        if (ConnectionsManager.getInstance(ygc.t0).isTestBackend()) {
            iArr = new int[]{0, 60, 300, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            strArr = new String[]{qf6.M0(2131748243, null), "Every minute", "Every 5 minutes", qf6.M0(2131748245, null), qf6.M0(2131748242, null), qf6.M0(2131748246, null), qf6.M0(2131748244, null), qf6.M0(2131748248, null), qf6.M0(2131748247, null), qf6.M0(2131748241, null)};
            textView = null;
        } else {
            iArr = new int[]{0, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            textView = null;
            strArr = new String[]{qf6.M0(2131748243, null), qf6.M0(2131748245, null), qf6.M0(2131748242, null), qf6.M0(2131748246, null), qf6.M0(2131748244, null), qf6.M0(2131748248, null), qf6.M0(2131748247, null), qf6.M0(2131748241, null)};
        }
        if (z) {
            calendar = calendar2;
            zArr3 = zArr2;
            i4 = i10;
            i5 = 0;
            viewGroup2 = viewGroup3;
            strArr2 = strArr;
            iArr2 = iArr;
            r7Var2 = r7Var;
            textView2 = textView;
            textView3 = textView2;
            dd7Var = textView3;
        } else {
            ?? frameLayout6 = new FrameLayout(context2);
            int v = wtb.v(i10, wtb.p1(0.075f, i8));
            String[] strArr3 = strArr;
            int p1 = wtb.p1(0.1f, i8);
            zArr3 = zArr2;
            textView3 = new TextView(context2);
            int[] iArr4 = iArr;
            calendar = calendar2;
            textView3.setTextSize(1, 13.0f);
            textView3.setTextColor(i8);
            i5 = 0;
            textView3.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
            int M = pl.M(14.0f);
            int v2 = wtb.v(v, p1);
            textView3.setBackground(wtb.i0(M, M, M, M, v, v2, v2));
            textView3.setGravity(17);
            i4 = i10;
            strArr2 = strArr3;
            dd7 dd7Var2 = new dd7(iArr4, iArr3, strArr2, textView3, (byte) 6);
            iArr2 = iArr4;
            dd7Var2.run();
            frameLayout6.addView(textView3, sye.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ViewGroup viewGroup4 = viewGroup3;
            viewGroup4.addView((View) frameLayout6, sye.o(-1, -2));
            r7Var2 = r7Var;
            dd7Var = dd7Var2;
            textView2 = frameLayout6;
            viewGroup2 = viewGroup4;
        }
        xbVar.setPadding(pl.M(34.0f), i5, pl.M(34.0f), i5);
        xbVar.setGravity(17);
        xbVar.setTextColor(ojVar.g);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(pl.o());
        int i11 = ojVar.h;
        float[] fArr = new float[1];
        fArr[i5] = 24.0f;
        xbVar.setBackground(otb.e(i11, fArr));
        viewGroup2.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
        int i12 = i4;
        final Calendar calendar3 = calendar;
        final boolean[] zArr6 = zArr3;
        xbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i13;
                zArr5[0] = false;
                if (j4 == j) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
                fv7 fv7Var6 = fv7Var5;
                li liVar = fv7Var3;
                mi miVar = fv7Var4;
                boolean g = rj.g(null, null, 0L, 0L, i13, fv7Var6, liVar, miVar);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, fv7Var6.getValue());
                calendar4.set(11, liVar.getValue());
                calendar4.set(12, miVar.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                boolean z2 = zArr6[0];
                pjVar.y((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], z2);
                ((ly0) rfdVar.a).w0.run();
            }
        });
        ly0 ly0Var2 = (ly0) rfdVar.a;
        ly0Var2.N = frameLayout3;
        ly0Var2.show();
        ly0Var2.setOnDismissListener(new eg(runnable, zArr5));
        ly0Var2.o0(i12);
        ly0Var2.H(i12);
        if (textView3 != null) {
            String[] strArr4 = strArr2;
            r7Var3 = r7Var2;
            i6 = 1;
            view = imageView;
            ly0Var = ly0Var2;
            textView3.setOnClickListener(new gh(frameLayout2, stbVar, ly0Var, (FrameLayout) textView2, iArr2, strArr4, iArr3, (dd7) dd7Var));
        } else {
            ly0Var = ly0Var2;
            r7Var3 = r7Var2;
            i6 = 1;
            view = imageView;
        }
        final gk5[] gk5VarArr = new gk5[i6];
        final ly0 ly0Var3 = ly0Var;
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
                l79 l79Var2 = l79Var;
                int i18 = l79Var2.b0;
                if (!z2) {
                    if (i18 >= 40) {
                        l79Var2.I(0);
                    }
                    l79Var2.L(40);
                    l79Var2.start();
                } else {
                    if (i18 < 40) {
                        l79Var2.I(40);
                    }
                    l79Var2.L(80);
                    l79Var2.start();
                }
                gk5[] gk5VarArr2 = gk5VarArr;
                gk5 gk5Var = gk5VarArr2[0];
                if (gk5Var != null) {
                    gk5Var.f(true);
                    gk5VarArr2[0] = null;
                }
                ah7 s1 = ah7.s1(ygc.t0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = ah7.s1(ygc.t0).M0(Long.valueOf(-j6));
                gk5 gk5Var2 = new gk5(context, 3);
                gk5VarArr2[0] = gk5Var2;
                gk5Var2.s();
                gk5Var2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                gk5Var2.r(20.0f);
                gk5Var2.t(pl.M(12.0f), pl.M(4.0f), wtb.p1(0.25f, -16777216));
                if (oe2.V(M02)) {
                    if (zArr8[0]) {
                        i17 = 2131745566;
                    } else {
                        i17 = 2131745570;
                    }
                    M0 = qf6.M0(i17, null);
                } else if (M02 == null && X12 != null) {
                    if (j6 == j4) {
                        if (zArr8[0]) {
                            i15 = 2131745563;
                        } else {
                            i15 = 2131745567;
                        }
                        M0 = qf6.M0(i15, null);
                    } else {
                        if (zArr8[0]) {
                            i14 = 2131745565;
                        } else {
                            i14 = 2131745569;
                        }
                        M0 = qf6.a0(null, null, i14, mhc.l(X12));
                    }
                } else {
                    if (zArr8[0]) {
                        i13 = 2131745564;
                    } else {
                        i13 = 2131745568;
                    }
                    M0 = qf6.M0(i13, null);
                }
                gk5Var2.u(M0);
                gk5Var2.d = 5000L;
                if (r7Var3 != null) {
                    i16 = 42;
                } else {
                    i16 = -8;
                }
                gk5Var2.o(1.0f, -(i16 + 20));
                gk5Var2.r0 = new ch(gk5Var2, (byte) 0);
                ly0 ly0Var4 = ly0Var3;
                ly0Var4.b.setClipToPadding(false);
                ly0Var4.b.setClipChildren(false);
                ly0Var4.b.addView(gk5Var2, sye.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                gk5Var2.w();
            }
        });
        return rfdVar;
    }

    public static rfd I(Context context, long j, pj pjVar, stb stbVar) {
        return H(context, j, -1L, 0, false, pjVar, null, new oj(stbVar), stbVar);
    }

    public static void J(Context context, long j, pj pjVar) {
        H(context, j, -1L, 0, false, pjVar, null, new oj(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, stb stbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        if (str == null) {
            str = qf6.M0(2131689472, null);
        }
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = str;
        qdVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(qf6.M0(2131747545, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.j(str3, new be(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static qd M(Context context, stb stbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = str;
        qdVar.U = charSequence;
        alertDialog$Builder.j(str2, new be(runnable, (byte) 4));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        return qdVar;
    }

    public static m8 N(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, View view, float f, float f2) {
        if (view != null) {
            m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
            m8Var.e = true;
            m8Var.c = (short) 220;
            m8Var.setOutsideTouchable(true);
            m8Var.setClippingEnabled(true);
            m8Var.setAnimationStyle(2131755192);
            m8Var.setFocusable(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE));
            m8Var.setInputMethodMode(2);
            m8Var.getContentView().setFocusableInTouchMode(true);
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
            m8Var.showAtLocation(view.getRootView(), 0, (int) ((f3 + f) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() / 2.0f)), (int) ((f4 + f2) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() / 2.0f)));
            m8Var.b();
            return m8Var;
        }
        return null;
    }

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, stb stbVar, nj7 nj7Var) {
        View view;
        Activity X = pl.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        qd[] qdVarArr = new qd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = str;
        qdVar.U = str2;
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i2 = wtb.j5;
        uub.X(editTextBoldCursor, i2, stbVar);
        uub.D(editTextBoldCursor, wtb.Oi, stbVar);
        editTextBoldCursor.setHint(str3);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setInputType(147457);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setPadding(pl.M(16.0f), pl.M(11.0f), pl.M(16.0f), pl.M(11.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(wtb.q6, stbVar);
        if (str4 != null) {
            editTextBoldCursor.setText(str4);
        }
        editTextBoldCursor.setOnEditorActionListener(new jf(editTextBoldCursor, i, nj7Var, qdVarArr, view, (byte) 0));
        editTextBoldCursor.addTextChangedListener(new oi(i, editTextBoldCursor));
        ShapeDrawable b0 = wtb.b0(pl.M(22.0f), wtb.p1(0.06f, wtb.v0(i2, stbVar)));
        qub K = uub.K(0.06f, i2);
        editTextBoldCursor.setBackground(b0);
        uub.j(editTextBoldCursor, b0, K, null, stbVar);
        LinearLayout i3 = ep9.i(context, 1);
        i3.addView((View) editTextBoldCursor, sye.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(i3);
        qdVar.a = Math.min(pl.M(320.0f), (pl.q.x * 85) / 100);
        alertDialog$Builder.j(str5, new kf((Object) editTextBoldCursor, i, nj7Var, (byte) 0));
        alertDialog$Builder.g(qf6.M0(2131752562, null), new e((byte) 19));
        qdVarArr[0] = qdVar;
        if (eVar != null) {
            pl.W2(X, eVar.getClassGuid());
        }
        qd qdVar2 = qdVarArr[0];
        qdVar2.k0 = false;
        qdVar2.setOnDismissListener(new lf(editTextBoldCursor, eVar, X, (byte) 0));
        qdVarArr[0].setOnShowListener(new mf(editTextBoldCursor, (byte) 0));
        qdVarArr[0].show();
        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
    }

    public static void P(Context context, e eVar, stb stbVar, nj7 nj7Var) {
        O(context, eVar, qf6.M0(2131744439, null), qf6.M0(2131744446, null), qf6.M0(2131744420, null), null, 12, qf6.M0(2131751710, null), stbVar, nj7Var);
    }

    public static rfd Q(Context context, long j, final pj pjVar, stb stbVar, int i) {
        int i2;
        final int i3;
        int i4;
        int i5;
        int i6;
        int w0 = wtb.w0(null, wtb.j5, false);
        int w02 = wtb.w0(null, wtb.h5, false);
        wtb.w0(null, wtb.Aj, false);
        wtb.w0(null, wtb.Ej, false);
        wtb.w0(null, wtb.E8, false);
        wtb.w0(null, wtb.G8, false);
        int i7 = wtb.i6;
        wtb.w0(null, i7, false);
        int w03 = wtb.w0(null, wtb.Ji, false);
        int w04 = wtb.w0(null, wtb.Fi, false);
        wtb.w0(null, wtb.Hi, false);
        if (context == null) {
            return null;
        }
        final rfd rfdVar = new rfd(context, stbVar);
        ((ly0) rfdVar.a).u0 = false;
        final fv7 fv7Var = new fv7(context, stbVar);
        fv7Var.setTextColor(w0);
        fv7Var.setTextOffset(pl.M(10.0f));
        fv7Var.setItemCount(5);
        final ?? fv7Var2 = new fv7(context, stbVar);
        fv7Var2.setWrapSelectorWheel(true);
        fv7Var2.setAllItemsCount(24);
        fv7Var2.setItemCount(5);
        fv7Var2.setTextColor(w0);
        fv7Var2.setTextOffset(-pl.M(10.0f));
        final ?? fv7Var3 = new fv7(context, stbVar);
        fv7Var3.setWrapSelectorWheel(true);
        fv7Var3.setAllItemsCount(60);
        fv7Var3.setItemCount(5);
        fv7Var3.setTextColor(w0);
        fv7Var3.setTextOffset(-pl.M(34.0f));
        ii iiVar = new ii(context, fv7Var, fv7Var2, fv7Var3, (byte) 7);
        iiVar.setOrientation(1);
        LinearLayout i8 = ep9.i(context, 1);
        iiVar.addView(i8, sye.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131744010;
        } else {
            i2 = 2131746809;
        }
        textView.setText(qf6.M0(i2, null));
        textView.setTextColor(w0);
        zt2.s(textView, 1, 20.0f);
        i8.addView(textView, sye.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new p8((byte) 2));
        TextView textView2 = new TextView(context);
        uub.X(textView2, wtb.z6, stbVar);
        zt2.q(14.0f, 1, 2131746808, textView2, null);
        i8.addView(textView2, sye.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new p8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        iiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i9 = calendar.get(1);
        ku2 ku2Var = ah7.s1(ygc.t0).n4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = ku2Var.g(timeUnit) << 1;
        final long g2 = ah7.s1(ygc.t0).n4.j.g(timeUnit) - 86400;
        final xb xbVar = new xb(context, (byte) 8);
        linearLayout.addView(fv7Var, sye.l(0.5f, 0, 270));
        fv7Var.setMinValue(0);
        fv7Var.setMaxValue(365);
        fv7Var.setWrapSelectorWheel(false);
        fv7Var.setFormatter(new ge(i9, (byte) 1));
        if (i == 1) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        dv7 dv7Var = new dv7() {
            @Override
            public final void e(fv7 fv7Var4, int i10) {
                rj.g(xb.this, null, g, g2, i3, fv7Var, fv7Var2, fv7Var3);
            }
        };
        fv7Var.setOnValueChangedListener(dv7Var);
        fv7Var2.setMinValue(0);
        fv7Var2.setMaxValue(23);
        linearLayout.addView((View) fv7Var2, sye.l(0.2f, 0, 270));
        fv7Var2.setFormatter(new e((byte) 23));
        fv7Var2.setOnValueChangedListener(dv7Var);
        fv7Var3.setMinValue(0);
        fv7Var3.setMaxValue(59);
        fv7Var3.setValue(0);
        fv7Var3.setFormatter(new e((byte) 24));
        linearLayout.addView((View) fv7Var3, sye.l(0.3f, 0, 270));
        fv7Var3.setOnValueChangedListener(dv7Var);
        if (j > 0 && j != 2147483646) {
            long j2 = 1000 * j;
            i4 = w02;
            i5 = i7;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j2);
            if (timeInMillis >= 0) {
                fv7Var3.setValue(calendar.get(12));
                fv7Var2.setValue(calendar.get(11));
                fv7Var.setValue(timeInMillis);
            }
        } else {
            i4 = w02;
            i5 = i7;
        }
        final boolean[] zArr = {true};
        g(xbVar, null, g, g2, i3, fv7Var, fv7Var2, fv7Var3);
        xbVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(pl.o());
        xbVar.setBackground(otb.e(w04, 8.0f));
        iiVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 4));
        final int i10 = i3;
        xbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zArr[0] = false;
                long j3 = g;
                long j4 = g2;
                byte b = i10;
                fv7 fv7Var4 = fv7Var;
                jj jjVar = fv7Var2;
                kj kjVar = fv7Var3;
                boolean g3 = rj.g(null, null, j3, j4, b, fv7Var4, jjVar, kjVar);
                long epochMilli = LocalDate.now().plusDays(fv7Var4.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, jjVar.getValue());
                calendar2.set(12, kjVar.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                pjVar.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((ly0) rfdVar.a).w0.run();
            }
        });
        d5f.b(xbVar, 0.02f, 1.2f);
        xb xbVar2 = new xb(context, (byte) 9);
        xbVar2.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        xbVar2.setGravity(17);
        if (i == 1) {
            i6 = 2131748214;
        } else {
            i6 = 2131746806;
        }
        xbVar2.setText(qf6.M0(i6, null));
        xbVar2.setTextColor(w04);
        xbVar2.setTextSize(1, 14.0f);
        int M = pl.M(8.0f);
        int i11 = wtb.d6;
        int w05 = wtb.w0(null, i11, false);
        int w06 = wtb.w0(null, i5, false);
        fg0 i0 = wtb.i0(M, M, M, M, w05, w06, w06);
        qub M2 = uub.M(i11);
        qub M3 = uub.M(i5);
        xbVar2.setBackground(i0);
        uub.j(xbVar2, i0, M2, M3, null);
        iiVar.addView(xbVar2, sye.t(-1, 48, 83, 16, 0, 16, 16));
        xbVar2.setOnClickListener(new c0(zArr, pjVar, rfdVar, (byte) 3));
        d5f.b(xbVar2, 0.02f, 1.2f);
        ly0 ly0Var = (ly0) rfdVar.a;
        ly0Var.N = iiVar;
        ly0Var.show();
        ly0Var.setOnDismissListener(new h5(zArr));
        ly0Var.o0(i4);
        ly0Var.H(i4);
        return rfdVar;
    }

    public static qd R(e eVar, stb stbVar) {
        URLSpan[] uRLSpanArr;
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        oa6 oa6Var = new oa6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(qf6.M0(2131753970, null).replace("\n", "<br>")));
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new dj(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        oa6Var.setText(spannableString);
        oa6Var.setTextSize(1, 16.0f);
        uub.G(oa6Var, wtb.k5, stbVar);
        uub.C(oa6Var, wtb.l5, stbVar);
        oa6Var.setPadding(pl.M(23.0f), 0, pl.M(23.0f), 0);
        oa6Var.setMovementMethod(new ll((byte) 0));
        uub.X(oa6Var, wtb.j5, stbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, eVar.getParentActivity());
        alertDialog$Builder.n(oa6Var);
        String M0 = qf6.M0(2131753971, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        alertDialog$Builder.j(qf6.M0(2131753969, null), new h6(eVar, (byte) 3));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        return qdVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, stb stbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        alertDialog$Builder.a.S = qf6.M0(2131748330, null);
        fv7 fv7Var = new fv7(context, null);
        fv7Var.setMinValue(0);
        fv7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            fv7Var.setValue(i);
        } else if (i == 30) {
            fv7Var.setValue(16);
        } else if (i == 60) {
            fv7Var.setValue(17);
        } else if (i == 3600) {
            fv7Var.setValue(18);
        } else if (i == 86400) {
            fv7Var.setValue(19);
        } else if (i == 604800) {
            fv7Var.setValue(20);
        } else if (i == 0) {
            fv7Var.setValue(0);
        }
        fv7Var.setFormatter(new jg((byte) 8));
        alertDialog$Builder.n(fv7Var);
        alertDialog$Builder.g(qf6.M0(2131751311, null), new o(encryptedChat, fv7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, vtb vtbVar, utb utbVar) {
        utb utbVar2;
        int i2;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        String str2 = null;
        editTextBoldCursor.setBackground(null);
        uub.F(editTextBoldCursor, wtb.u5, wtb.v5, wtb.q7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = qf6.M0(2131748001, null);
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.j(qf6.M0(2131751710, null), new dx9((byte) 26));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(pl.U2(qf6.M0(2131751071, null)));
        } else {
            textView.setText(qf6.M0(2131751072, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(pl.M(23.0f), pl.M(12.0f), pl.M(23.0f), pl.M(6.0f));
        int i3 = wtb.j5;
        uub.X(textView, i3, null);
        linearLayout.addView(textView, sye.o(-1, -2));
        editTextBoldCursor.setTextSize(1, 16.0f);
        uub.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.B(wtb.G6, null);
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, pl.M(4.0f), 0, 0);
        linearLayout.addView((View) editTextBoldCursor, sye.t(-1, 36, 51, 24, 6, 24, 0));
        editTextBoldCursor.setOnEditorActionListener(new uh((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        a10.r(9306112, hashMap, "Berry", 14598550, "Brandy");
        a10.r(8391495, hashMap, "Cherry", 16744272, "Coral");
        a10.r(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        a10.r(14725375, hashMap, "Mauve", 16761035, "Pink");
        a10.r(16711680, hashMap, "Red", 16711807, "Rose");
        a10.r(8406555, hashMap, "Russet", 16720896, "Scarlet");
        a10.r(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        a10.r(16760576, hashMap, "Amber", 15438707, "Apricot");
        a10.r(16508850, hashMap, "Banana", 10601738, "Citrus");
        a10.r(11560192, hashMap, "Ginger", 16766720, "Gold");
        a10.r(16640272, hashMap, "Lemon", 16753920, "Orange");
        a10.r(16770484, hashMap, "Peach", 16739155, "Persimmon");
        a10.r(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        a10.r(16763004, hashMap, "Topaz", 16776960, "Yellow");
        a10.r(3688720, hashMap, "Clover", 8628829, "Cucumber");
        a10.r(5294200, hashMap, "Emerald", 11907932, "Olive");
        a10.r(65280, hashMap, "Green", 43115, "Jade");
        a10.r(2730887, hashMap, "Jungle", 12582656, "Lime");
        a10.r(776785, hashMap, "Malachite", 10026904, "Mint");
        a10.r(11394989, hashMap, "Moss", 3234721, "Azure");
        a10.r(255, hashMap, "Blue", 18347, "Cobalt");
        a10.r(5204422, hashMap, "Indigo", 96647, "Lagoon");
        a10.r(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        a10.r(128, hashMap, "Navy", 3101086, "Sapphire");
        a10.r(7788522, hashMap, "Sky", 32896, "Teal");
        a10.r(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        a10.r(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        a10.r(13148872, hashMap, "Lilac", 11894492, "Lavender");
        a10.r(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        a10.r(6684825, hashMap, "Purple", 14204888, "Thistle");
        a10.r(14315734, hashMap, "Orchid", 2361920, "Violet");
        a10.r(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        a10.r(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        a10.r(7365973, hashMap, "Coffee", 7956873, "Rum");
        a10.r(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        a10.r(12759680, hashMap, "Sand", 8924439, "Sienna");
        a10.r(7864585, hashMap, "Maple", 15787660, "Khaki");
        a10.r(12088115, hashMap, "Copper", 12144200, "Chestnut");
        a10.r(15653316, hashMap, "Almond", 16776656, "Cream");
        a10.r(12186367, hashMap, "Diamond", 11109127, "Honey");
        a10.r(16777200, hashMap, "Ivory", 15392968, "Pearl");
        a10.r(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        a10.r(16777215, hashMap, "White", 8421504, "Gray");
        a10.r(0, hashMap, "Black", 15266260, "Chrome");
        a10.r(3556687, hashMap, "Charcoal", 789277, "Ebony");
        a10.r(12632256, hashMap, "Silver", 16119285, "Smoke");
        a10.r(2499381, hashMap, "Steel", 5220413, "Apple");
        a10.r(8434628, hashMap, "Glacier", 16693933, "Melon");
        a10.r(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        if (utbVar == null) {
            utbVar2 = wtb.B0().i(false);
        } else {
            utbVar2 = utbVar;
        }
        if (utbVar2 == null || (i2 = utbVar2.c) == 0) {
            i2 = pl.q(wtb.r0())[0];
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
            str = x07.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        editTextBoldCursor.setText(str);
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        mf mfVar = new mf(editTextBoldCursor, (byte) 2);
        qd qdVar = alertDialog$Builder.a;
        qdVar.setOnShowListener(mfVar);
        eVar.showDialog(qdVar);
        editTextBoldCursor.requestFocus();
        qdVar.c(-1).setOnClickListener(new vh(eVar, editTextBoldCursor, utbVar, vtbVar, qdVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, qic qicVar) {
        if (activity == null) {
            return;
        }
        int w0 = wtb.w0(null, wtb.j5, false);
        int w02 = wtb.w0(null, wtb.h5, false);
        wtb.w0(null, wtb.Aj, false);
        wtb.w0(null, wtb.Ej, false);
        wtb.w0(null, wtb.E8, false);
        wtb.w0(null, wtb.G8, false);
        wtb.w0(null, wtb.i6, false);
        wtb.w0(null, wtb.Ji, false);
        wtb.w0(null, wtb.Fi, false);
        wtb.w0(null, wtb.Hi, false);
        ly0 i4 = op8.i(activity, false, 1, null);
        i4.u0 = false;
        ?? fv7Var = new fv7(activity, null);
        ii iiVar = new ii(activity, fv7Var);
        iiVar.setOrientation(0);
        iiVar.setWeightSum(1.0f);
        fv7Var.setAllItemsCount(24);
        fv7Var.setItemCount(5);
        fv7Var.setTextColor(w0);
        fv7Var.setGravity(5);
        fv7Var.setTextOffset(-pl.M(12.0f));
        ?? fv7Var2 = new fv7(activity, null);
        fv7Var2.setWrapSelectorWheel(true);
        fv7Var2.setAllItemsCount(60);
        fv7Var2.setItemCount(5);
        fv7Var2.setTextColor(w0);
        fv7Var2.setGravity(3);
        fv7Var2.setTextOffset(pl.M(12.0f));
        final rg rgVar = new rg(i2, i3, (hi) fv7Var, (ji) fv7Var2, i, iiVar);
        iiVar.addView((View) fv7Var, sye.l(0.5f, 0, 270));
        fv7Var.setFormatter(new jg((byte) 9));
        fv7Var.setOnValueChangedListener(new dv7() {
            @Override
            public final void e(fv7 fv7Var3, int i5) {
                byte b = r2;
                rg rgVar2 = rgVar;
                switch (b) {
                    case 0:
                        rgVar2.a(Boolean.TRUE);
                        return;
                    default:
                        rgVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        iiVar.addView((View) fv7Var2, sye.l(0.5f, 0, 270));
        fv7Var2.setFormatter(new jg((byte) 10));
        fv7Var2.setOnValueChangedListener(new dv7() {
            @Override
            public final void e(fv7 fv7Var3, int i5) {
                byte b = r2;
                rg rgVar2 = rgVar;
                switch (b) {
                    case 0:
                        rgVar2.a(Boolean.TRUE);
                        return;
                    default:
                        rgVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        rgVar.a(Boolean.FALSE);
        ki kiVar = new ki(activity, fv7Var, fv7Var2);
        kiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 8));
        kiVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
        kiVar.addView(iiVar, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        b61 b61Var = new b61(null, activity, true);
        b61Var.setRoundRadius(24);
        b61Var.i(qf6.M0(2131745384, null), false, true);
        b61Var.setOnClickListener(new g5(r1, (byte) 1));
        kiVar.addView(b61Var, sye.t(-1, 48, 0, 16, 12, 16, 12));
        i4.N = kiVar;
        i4.show();
        i4.setOnDismissListener(new lf(qicVar, fv7Var, fv7Var2, (byte) 1));
        i4.o0(w02);
        i4.H(w02);
        ly0[] ly0VarArr = {i4};
    }

    public static qd V(Activity activity, final long j, final long j2, String str, final Runnable runnable, stb stbVar) {
        String[] strArr;
        boolean z;
        final String str2 = str;
        SharedPreferences sharedPreferences = ah7.s1(ygc.t0).Z3;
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
            strArr = new String[]{qf6.M0(2131743251, null), qf6.M0(2131745078, null), qf6.M0(2131748466, null), qf6.M0(2131743250, null)};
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
            strArr = new String[]{qf6.M0(2131743250, null), qf6.M0(2131743251, null), qf6.M0(2131745078, null), qf6.M0(2131748466, null), qf6.M0(2131747535, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout l = zt2.l(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            t79 t79Var = new t79(activity, stbVar);
            t79Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
            t79Var.setTag(Integer.valueOf(i3));
            a(t79Var, wtb.g7, wtb.E5, stbVar);
            String str3 = strArr2[i3];
            if (iArr[0] == i3) {
                z = z2;
            } else {
                z = false;
            }
            t79Var.b(str3, z);
            l.addView(t79Var);
            t79Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = ah7.s1(ygc.t0).Z3.edit();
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
                        fu7.n(ygc.t0).f(j3, j2);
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
                            fu7.n(ygc.t0).g(2);
                        } else if (str4.equals("vibrate_group")) {
                            fu7.n(ygc.t0).g(0);
                        } else {
                            boolean equals = str4.equals("vibrate_react");
                            int i7 = ygc.t0;
                            if (equals) {
                                fu7.n(i7).g(4);
                            } else {
                                fu7.n(i7).g(1);
                            }
                        }
                    }
                    edit.commit();
                    alertDialog$Builder.a.M0.run();
                    runnable.run();
                }
            });
            i3++;
            str2 = str;
            z2 = true;
        }
        String M0 = qf6.M0(2131743252, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(qf6.M0(2131752562, null), null);
        return qdVar;
    }

    public static qd W(Context context, stb stbVar, String[] strArr, int i, String str, String str2, mv2 mv2Var) {
        stb stbVar2;
        boolean z;
        int i2;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    stbVar2 = stbVar;
                    z = true;
                    break;
                }
            }
        }
        stbVar2 = stbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, context);
        int i3 = wtb.L5;
        alertDialog$Builder.l(i, 72, wtb.w0(null, i3, false), null);
        alertDialog$Builder.m(i3, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder U2 = pl.U2(str);
        qd qdVar = alertDialog$Builder.a;
        qdVar.U = U2;
        if (z) {
            i2 = 2131747014;
        } else {
            i2 = 2131752882;
        }
        alertDialog$Builder.j(qf6.M0(i2, null), new ig(z, context, atomicBoolean, mv2Var, (byte) 0));
        alertDialog$Builder.g(qf6.M0(2131752877, null), new o(atomicBoolean, mv2Var, (byte) 6));
        qdVar.setOnDismissListener(new pf(atomicBoolean, mv2Var, (byte) 1));
        return qdVar;
    }

    public static void X(int i, long j, int i2, qic qicVar) {
        Y(i, j, i2, qicVar, 0L);
    }

    public static boolean Y(final int r24, final long r25, int r27, defpackage.qic r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj.Y(int, long, int, qic, long):boolean");
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, qic qicVar) {
        stb x73Var;
        stb stbVar;
        if (arrayList.isEmpty()) {
            qicVar.a(new HashMap());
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
            long M1 = ah7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = vh3.j(ah7.s1(i).P2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            c3b.v(i, false).P.put(l, Integer.valueOf(i2));
            int i6 = (M1 > j3 ? 1 : (M1 == j3 ? 0 : -1));
            if (i6 > 0) {
                i5++;
            }
            if (i6 > 0 && z && ah7.s1(i).a4.getLong(op8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i7 = i3;
        long max = j2 * Math.max(1, i2);
        if (!z && max > 0) {
            Activity v0 = pl.v0();
            e S = LaunchActivity.S();
            if (!PhotoViewer.r0().V0()) {
                if (S != null) {
                    if (!S.hasShownSheet()) {
                        x73Var = S.getResourceProvider();
                        stbVar = x73Var;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) pl.U2(qf6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) pl.U2(qf6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', qf6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                        f0(v0, qf6.M0(2131748297, null), spannableStringBuilder, qf6.M0(2131748310, null), qf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new te(i, max, stbVar, qicVar, v0, arrayList, hashMap), stbVar, true);
                        return true;
                    }
                } else {
                    stbVar = null;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) pl.U2(qf6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.append((CharSequence) pl.U2(qf6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', qf6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                    f0(v0, qf6.M0(2131748297, null), spannableStringBuilder2, qf6.M0(2131748310, null), qf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new te(i, max, stbVar, qicVar, v0, arrayList, hashMap), stbVar, true);
                    return true;
                }
            }
            x73Var = new x73();
            stbVar = x73Var;
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
            spannableStringBuilder22.append((CharSequence) pl.U2(qf6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
            spannableStringBuilder22.append((CharSequence) " ");
            spannableStringBuilder22.append((CharSequence) pl.U2(qf6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', qf6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
            f0(v0, qf6.M0(2131748297, null), spannableStringBuilder22, qf6.M0(2131748310, null), qf6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new te(i, max, stbVar, qicVar, v0, arrayList, hashMap), stbVar, true);
            return true;
        }
        qicVar.a(hashMap);
        return false;
    }

    public static void a(t79 t79Var, int i, int i2, stb stbVar) {
        for (int i3 = 0; i3 < t79Var.getChildCount(); i3++) {
            View childAt = t79Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                uub.O((RadioButton) childAt, i, i2, stbVar);
                return;
            }
        }
        t79Var.a(wtb.v0(i, stbVar), wtb.v0(i2, stbVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = ah7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = vh3.j(ah7.s1(i).P2(j));
        }
        if (M1 > 0 && M1 > ah7.s1(i).a4.getLong(op8.n(j, "ask_paid_message_", "_price"), 0L)) {
            return true;
        }
        return false;
    }

    public static void b(fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3) {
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
        fv7Var3.setMaxValue(i7);
        fv7Var3.setMinValue(i4);
        int value = fv7Var3.getValue();
        if (value == i7) {
            i = i8;
        } else {
            i = 11;
        }
        fv7Var2.setMaxValue(i);
        if (value == i4) {
            i2 = i5;
        } else {
            i2 = 0;
        }
        fv7Var2.setMinValue(i2);
        int value2 = fv7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i7 && value2 == i8) {
            actualMaximum = Math.min(i9, actualMaximum);
        }
        fv7Var.setMaxValue(actualMaximum);
        if (value == i4 && value2 == i5) {
            i3 = i6;
        }
        fv7Var.setMinValue(i3);
    }

    public static void b0(qj qjVar, qd qdVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            pl.v1(qjVar);
            String obj = qjVar.getText().toString();
            int i = wtb.a;
            vtb vtbVar = new vtb();
            File h = a.h();
            vtbVar.b = new File(h, "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            vtbVar.a = obj;
            wtb.g0 = wtb.Z0(wtb.I.j0);
            vtbVar.F = ygc.t0;
            wtb.v1(vtbVar, true, true, false);
            es7.e().k(es7.r4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), vtbVar);
            qdVar.dismiss();
            SharedPreferences e1 = ah7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), qf6.M0(2131751667, null), 1).show();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public static long c(b61 b61Var, fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3, fv7 fv7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((fv7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (fv7Var2.getValue() - 120) % 12);
        fv7Var.setMinValue(1);
        fv7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = fv7Var.getValue();
        int value3 = fv7Var3.getValue();
        int value4 = fv7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (b61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            b61Var.setText(qf6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    public static defpackage.qd c0(final int r23, org.telegram.tgnet.TLRPC.TL_error r24, org.telegram.ui.ActionBar.e r25, org.telegram.tgnet.TLObject r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):qd");
    }

    public static void d(fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3) {
        int i;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 1;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        fv7Var3.setMinValue(i3);
        int value = fv7Var3.getValue();
        if (value == i3) {
            i = i4;
        } else {
            i = 0;
        }
        fv7Var2.setMinValue(i);
        int value2 = fv7Var2.getValue();
        if (value == i3 && value2 == i4) {
            i2 = i5;
        }
        fv7Var.setMinValue(i2);
    }

    public static void d0(Context context, stb stbVar, String str, TLRPC.WebPage webPage, final qic qicVar, t72 t72Var) {
        final View view;
        Activity X = pl.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        final qd[] qdVarArr = new qd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        String M0 = qf6.M0(2131746867, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131746868, null);
        final ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = wtb.j5;
        uub.X(editTextBoldCursor, i, stbVar);
        uub.D(editTextBoldCursor, wtb.Oi, stbVar);
        editTextBoldCursor.setHint(qf6.M0(2131746866, null));
        editTextBoldCursor.setInputType(17);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setSingleLine(false);
        editTextBoldCursor.setPadding(pl.M(16.0f), pl.M(13.0f), pl.M(16.0f), pl.M(13.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(wtb.q6, stbVar);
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
                vi viVar = vi.this;
                String trim = viVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    matches = false;
                } else {
                    matches = rj.a.matcher(trim.trim()).matches();
                }
                if (!matches) {
                    pl.B3(viVar);
                    return true;
                }
                qicVar.a(trim);
                qd qdVar2 = qdVarArr[0];
                if (qdVar2 != null) {
                    qdVar2.dismiss();
                }
                View view2 = view;
                if (view2 != null) {
                    view2.requestFocus();
                }
                return true;
            }
        });
        ShapeDrawable b0 = wtb.b0(pl.M(22.0f), wtb.p1(0.06f, wtb.v0(i, stbVar)));
        qub K = uub.K(0.06f, i);
        editTextBoldCursor.setBackground(b0);
        uub.j(editTextBoldCursor, b0, K, null, stbVar);
        LinearLayout i2 = ep9.i(context, 1);
        i2.addView((View) editTextBoldCursor, sye.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
        int i3 = q4d.f;
        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
            q4d q4dVar = new q4d(context, stbVar);
            q4dVar.setWebPage(webPage);
            i2.addView(q4dVar, sye.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
        }
        alertDialog$Builder.b();
        alertDialog$Builder.n(i2);
        qdVar.a = Math.min(pl.M(320.0f), (pl.q.x * 85) / 100);
        alertDialog$Builder.j(qf6.M0(2131751311, null), new o(editTextBoldCursor, qicVar, (byte) 8));
        alertDialog$Builder.g(qf6.M0(2131752562, null), new jg((byte) 7));
        if (t72Var != null) {
            alertDialog$Builder.h(qf6.M0(2131751555, null), new m0(t72Var, (byte) 14));
        }
        qdVarArr[0] = qdVar;
        qdVar.k0 = false;
        qdVar.setOnDismissListener(new o1(editTextBoldCursor, (byte) 2));
        qdVarArr[0].setOnShowListener(new qg(editTextBoldCursor, (byte) 0));
        qdVarArr[0].show();
        TextView textView = (TextView) qdVarArr[0].c(-3);
        if (textView != null) {
            uub.X(textView, wtb.q7, null);
        }
    }

    public static void e(TextView textView, fv7 fv7Var, ti tiVar, ui uiVar) {
        String str;
        String str2;
        int value = fv7Var.getValue();
        int value2 = tiVar.getValue();
        int value3 = uiVar.getValue();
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
            str = qf6.G(i, "Days", new Object[0]);
        }
        if (i2 <= 0) {
            str2 = "";
        } else {
            str2 = qf6.G(i2, "Hours", new Object[0]);
        }
        if (i3 > 0) {
            str3 = qf6.G(i3, "Minutes", new Object[0]);
        }
        textView.setText(qf6.a0(null, null, 2131746888, qf6.a0(null, null, 2131746887, str, str2, str3).trim()));
    }

    public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
        if (tL_error != null && tL_error.code != 406 && tL_error.text != null && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = qf6.M0(2131689472, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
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
                    qdVar.U = qf6.M0(2131748501, null);
                    break;
                case 1:
                    qdVar.U = qf6.M0(2131746306, null);
                    break;
                case 2:
                    qdVar.U = qf6.M0(2131751705, null);
                    break;
                case 3:
                case '\b':
                case '\r':
                    if (z) {
                        qdVar.U = qf6.M0(2131752228, null);
                        break;
                    } else {
                        qdVar.U = qf6.M0(2131749135, null);
                        break;
                    }
                case 4:
                    qdVar.U = qf6.M0(2131743366, null);
                    break;
                case 5:
                    qdVar.U = qf6.M0(2131747844, null);
                    alertDialog$Builder.g(qf6.M0(2131748074, null), new h6(eVar, (byte) 2));
                    break;
                case 6:
                    if (z) {
                        qdVar.U = qf6.M0(2131752226, null);
                        break;
                    } else {
                        qdVar.U = qf6.M0(2131749133, null);
                        break;
                    }
                case 7:
                case 11:
                    if (tLObject instanceof TLRPC.TL_channels_inviteToChannel) {
                        qdVar.U = qf6.M0(2131754357, null);
                        break;
                    } else {
                        qdVar.U = qf6.M0(2131754470, null);
                        break;
                    }
                case '\t':
                    qdVar.U = qf6.M0(2131742383, null);
                    break;
                case '\n':
                    qdVar.U = qf6.M0(2131754458, null);
                    break;
                case '\f':
                    if (z) {
                        qdVar.U = qf6.M0(2131752229, null);
                        break;
                    } else {
                        qdVar.U = qf6.M0(2131749136, null);
                        break;
                    }
                case 14:
                    if (z) {
                        qdVar.U = qf6.M0(2131752227, null);
                        break;
                    } else {
                        qdVar.U = qf6.M0(2131749134, null);
                        break;
                    }
                case 15:
                    qdVar.S = qf6.M0(2131752240, null);
                    if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                        qdVar.U = qf6.M0(2131752242, null);
                        break;
                    } else {
                        qdVar.U = qf6.M0(2131752241, null);
                        break;
                    }
                case 16:
                    qdVar.S = qf6.M0(2131752240, null);
                    qdVar.U = qf6.M0(2131743395, null);
                    break;
                case 17:
                    if (z) {
                        qdVar.U = qf6.M0(2131752225, null);
                        break;
                    } else {
                        qdVar.U = qf6.M0(2131749132, null);
                        break;
                    }
                case 18:
                    qdVar.U = qf6.M0(2131754469, null);
                    break;
                case 19:
                    if (z2) {
                        qdVar.U = qf6.M0(2131748857, null);
                        break;
                    } else if (z) {
                        qdVar.U = qf6.M0(2131748858, null);
                        break;
                    } else {
                        qdVar.U = qf6.M0(2131748855, null);
                        break;
                    }
                case 20:
                    qdVar.S = qf6.M0(2131742941, null);
                    qdVar.U = qf6.M0(2131743011, null);
                    break;
                default:
                    qdVar.U = qf6.M0(2131751062, null) + "\n" + tL_error.text;
                    break;
            }
            a10.u(null, 2131747545, alertDialog$Builder, null);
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
                    user = ah7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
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
                pl.f3(new ob7(i, chat, arrayList, arrayList2, arrayList3, (byte) 1), 200L);
            }
        }
    }

    public static qd f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, qic qicVar, stb stbVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        if (activity == null) {
            qicVar.a(Boolean.FALSE);
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        ji2[] ji2VarArr = new ji2[1];
        boolean[] zArr = {false};
        xb xbVar = new xb(activity, (byte) 10);
        es7.i(xbVar);
        uub.X(xbVar, wtb.j5, stbVar);
        xbVar.setTextSize(1, 16.0f);
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        xbVar.setGravity(i | 48);
        xbVar.setText(charSequence);
        ai aiVar = new ai(activity, ji2VarArr, (byte) 1);
        qd qdVar = alertDialog$Builder.a;
        qdVar.H = (byte) 6;
        alertDialog$Builder.n(aiVar);
        TextView textView = new TextView(activity);
        zt2.t(textView, wtb.E8, stbVar, 1, 20.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (qf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (qf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        aiVar.addView(textView, sye.d(-1, -2.0f, i3 | 48, 24.0f, 8.0f, 24.0f, 0.0f));
        if (qf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        aiVar.addView(xbVar, sye.d(-2, -2.0f, i4 | 48, 24.0f, 48.0f, 24.0f, 6.0f));
        if (!TextUtils.isEmpty(charSequence2)) {
            ji2 ji2Var = new ji2(1, stbVar, activity);
            ji2VarArr[0] = ji2Var;
            int i7 = wtb.i6;
            fg0 f0 = wtb.f0(wtb.v0(i7, stbVar), 7, pl.M(12.0f));
            qub M2 = uub.M(i7);
            ji2Var.setBackground(f0);
            uub.j(ji2Var, f0, null, M2, stbVar);
            ji2VarArr[0].setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ji2VarArr[0].getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (qf6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            layoutParams.gravity = i5 | 16;
            ji2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
            ji2VarArr[0].e(charSequence2, "", false, false, false);
            ji2 ji2Var2 = ji2VarArr[0];
            if (qf6.a0) {
                i6 = pl.M(4.0f);
            } else {
                i6 = 0;
            }
            int M3 = pl.M(12.0f);
            if (qf6.a0) {
                M = 0;
            } else {
                M = pl.M(4.0f);
            }
            ji2Var2.setPadding(i6, M3, M, pl.M(12.0f));
            aiVar.addView(ji2VarArr[0], sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
            ji2VarArr[0].setOnClickListener(new le(zArr, (byte) 0));
        }
        alertDialog$Builder.j(str2, new me((byte) 0, qicVar, zArr));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        if (z) {
            qdVar.Y0 = true;
        }
        qdVar.show();
        return qdVar;
    }

    public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3) {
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
        int value = fv7Var.getValue();
        int value2 = fv7Var2.getValue();
        int value3 = fv7Var3.getValue();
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
        fv7Var.setMinValue(0);
        int i15 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i15 > 0) {
            fv7Var.setMaxValue(i3);
        }
        int value4 = fv7Var.getValue();
        if (value4 == 0) {
            i6 = i13;
        } else {
            i6 = 0;
        }
        fv7Var2.setMinValue(i6);
        if (i15 > 0) {
            if (value4 == i3) {
                i10 = i4;
            } else {
                i10 = 23;
            }
            fv7Var2.setMaxValue(i10);
        }
        int value5 = fv7Var2.getValue();
        if (value4 == 0 && value5 == i13) {
            i7 = i14;
        } else {
            i7 = 0;
        }
        fv7Var3.setMinValue(i7);
        if (i15 > 0) {
            if (value4 == i3 && value5 == i4) {
                i9 = i12;
            } else {
                i9 = 59;
            }
            fv7Var3.setMaxValue(i9);
        }
        int value6 = fv7Var3.getValue();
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
            textView.setText(qf6.D0().w0((i * 3) + i8).format(timeInMillis2));
        }
        if (textView2 != null) {
            int i17 = (int) ((timeInMillis2 - j3) / 1000);
            if (i17 > 86400) {
                z2 = false;
                G = qf6.G(Math.round(i17 / 86400.0f), "DaysSchedule", new Object[0]);
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (i17 >= 3600) {
                    G = qf6.G(Math.round(i17 / 3600.0f), "HoursSchedule", new Object[0]);
                } else if (i17 >= 60) {
                    G = qf6.G(Math.round(i17 / 60.0f), "MinutesSchedule", new Object[0]);
                } else {
                    G = qf6.G(i17, "SecondsSchedule", new Object[0]);
                }
            }
            if (textView2.getTag() != null) {
                z = true;
                Object[] objArr = new Object[1];
                objArr[z2 ? 1 : 0] = G;
                textView2.setText(qf6.a0("VoipChannelScheduleInfo", null, 2131743098, objArr));
            } else {
                z = true;
                Object[] objArr2 = new Object[1];
                objArr2[z2 ? 1 : 0] = G;
                textView2.setText(qf6.a0("VoipGroupScheduleInfo", null, 2131742977, objArr2));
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

    public static void g0(org.telegram.ui.ActionBar.e r29, long r30, final org.telegram.tgnet.TLRPC.User r32, final org.telegram.tgnet.TLRPC.Chat r33, final org.telegram.tgnet.TLRPC.EncryptedChat r34, final boolean r35, org.telegram.tgnet.TLRPC.ChatFull r36, final defpackage.ij7 r37, defpackage.stb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj.g0(org.telegram.ui.ActionBar.e, long, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, boolean, org.telegram.tgnet.TLRPC$ChatFull, ij7, stb):void");
    }

    public static boolean h(Context context, int i, long j, boolean z) {
        TLRPC.Chat M0;
        if (vh3.y(j) && (M0 = ah7.s1(i).M0(Long.valueOf(-j))) != null && M0.slowmode_enabled && !oe2.N(M0)) {
            if (!z) {
                TLRPC.ChatFull N0 = ah7.s1(i).N0(M0.id);
                if (N0 == null) {
                    N0 = pj7.a0(i).F0(M0.id, oe2.T(M0), new CountDownLatch(1), false, false, 0);
                }
                if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                    z = true;
                }
            }
            if (z) {
                K(context, M0.title, qf6.M0(2131745014, null)).o();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void h0(cw1 cw1Var, u87 u87Var, long j, stb stbVar, jn1 jn1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        int M;
        int M2;
        if (cw1Var.getParentActivity() != null && u87Var != null) {
            k5 accountInstance = cw1Var.getAccountInstance();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                user = ah7.s1(accountInstance.a).X1(Long.valueOf(j));
            } else {
                user = null;
            }
            if (i < 0) {
                chat = ah7.s1(accountInstance.a).M0(Long.valueOf(-j));
            } else {
                chat = null;
            }
            if (user != null || chat != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, cw1Var.getParentActivity());
                qd qdVar = alertDialog$Builder.a;
                qdVar.Q0 = false;
                qdVar.O = new o1(jn1Var, (byte) 3);
                qdVar.S = qf6.M0(2131753677, null);
                if (user != null) {
                    qdVar.U = pl.U2(qf6.a0("BlockUserReplyAlert", null, 2131753671, mhc.k(user, true)));
                } else {
                    qdVar.U = pl.U2(qf6.a0("BlockUserReplyAlert", null, 2131753671, chat.title));
                }
                LinearLayout linearLayout = new LinearLayout(cw1Var.getParentActivity());
                linearLayout.setOrientation(1);
                ji2[] ji2VarArr = {new ji2(1, stbVar, cw1Var.getParentActivity())};
                ji2VarArr[0].setBackgroundDrawable(wtb.L0(false));
                ji2VarArr[0].setTag(0);
                ji2VarArr[0].e(qf6.M0(2131751459, null), "", true, false, false);
                ji2 ji2Var = ji2VarArr[0];
                if (qf6.a0) {
                    M = pl.M(16.0f);
                } else {
                    M = pl.M(8.0f);
                }
                if (qf6.a0) {
                    M2 = pl.M(8.0f);
                } else {
                    M2 = pl.M(16.0f);
                }
                ji2Var.setPadding(M, 0, M2, 0);
                linearLayout.addView(ji2VarArr[0], sye.o(-1, -2));
                ji2VarArr[0].setOnClickListener(new re(ji2VarArr, (byte) 1));
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(qf6.M0(2131753680, null), new sh(user, accountInstance, cw1Var, chat, u87Var, ji2VarArr, stbVar));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                cw1Var.showDialog(qdVar);
                TextView textView = (TextView) qdVar.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, null);
                }
            }
        }
    }

    public static qd i(Activity activity, nj njVar) {
        if (ygc.c() < 2) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        qd qdVar = alertDialog$Builder.a;
        cd cdVar = qdVar.M0;
        qd[] qdVarArr = new qd[1];
        LinearLayout l = zt2.l(activity, 1);
        for (int i = 0; i < 4; i++) {
            if (ygc.h(i).f() != null) {
                l5 l5Var = new l5(activity, false);
                l5Var.f = i;
                TLRPC.User f = ygc.h(i).f();
                pc0 pc0Var = l5Var.e;
                pc0Var.q(f);
                l5Var.a.l(jx2.m(0, f.first_name, f.last_name), false);
                bf0 bf0Var = l5Var.c;
                bf0Var.getImageReceiver().d = i;
                bf0Var.g(f, pc0Var);
                l5Var.d.setVisibility(4);
                l5Var.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
                l5Var.setBackgroundDrawable(wtb.L0(false));
                l.addView(l5Var, sye.o(-1, 50));
                l5Var.setOnClickListener(new c0(qdVarArr, cdVar, njVar, (byte) 4));
            }
        }
        qdVar.S = qf6.M0(2131745383, null);
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(qf6.M0(2131752562, null), null);
        qdVarArr[0] = qdVar;
        return qdVar;
    }

    public static void i0(Context context, int i, long j) {
        ly0 g = ep9.g(1, null, context, false);
        LinearLayout i2 = ep9.i(context, 1);
        i2.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i2.addView(frameLayout, sye.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232793);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, sye.e(-1, -1, 17));
        int M = pl.M(80.0f);
        int i3 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.w0(null, i3, false));
        qub M2 = uub.M(i3);
        frameLayout2.setBackground(K);
        uub.j(frameLayout2, K, M2, null, null);
        frameLayout.addView(frameLayout2, sye.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        int i4 = wtb.G6;
        zt2.t(textView, i4, null, 1, 20.0f);
        textView.setText(qf6.M0(2131752597, null));
        textView.setGravity(17);
        TextView m = op8.m(i2, textView, sye.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
        uub.X(m, i4, null);
        m.setTextSize(1, 14.0f);
        ep9.q(null, null, 2131752598, new Object[]{vh3.k(i, j)}, m);
        m.setGravity(17);
        i2.addView(m, sye.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
        b61 b61Var = new b61(null, context, true);
        b61Var.i(qf6.M0(2131752599, null), false, true);
        i2.addView(b61Var, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
        g.N = i2;
        b61Var.setOnClickListener(new rh(i, b61Var, g, j));
        g.F();
        g.show();
    }

    public static qd j(Context context, stb stbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        String M0 = qf6.M0(2131754228, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.U = M0;
        int i = wtb.L5;
        alertDialog$Builder.l(2131624118, 72, wtb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(qf6.M0(2131747014, null), new yg(context, (byte) 0));
        alertDialog$Builder.g(qf6.M0(2131751729, null), null);
        return qdVar;
    }

    public static void j0(String str, e eVar) {
        String G;
        if (str != null && str.startsWith("FLOOD_WAIT") && eVar != null && eVar.getParentActivity() != null) {
            int intValue = Utilities.z(str).intValue();
            if (intValue < 60) {
                G = qf6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = qf6.G(intValue / 60, "Minutes", new Object[0]);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = qf6.M0(2131689472, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.a0("FloodWaitTime", null, 2131750638, G);
            alertDialog$Builder.j(qf6.M0(2131747545, null), null);
            eVar.showDialog(qdVar, true, null);
        }
    }

    public static void k(Context context, stb stbVar, pj pjVar) {
        int w0;
        int w02;
        int w03;
        int w04;
        int w05;
        if (context == null) {
            return;
        }
        int i = wtb.j5;
        if (stbVar != null) {
            w0 = stbVar.g(i);
            w02 = stbVar.g(wtb.h5);
            stbVar.g(wtb.Aj);
            stbVar.g(wtb.Ej);
            stbVar.g(wtb.E8);
            stbVar.g(wtb.G8);
            stbVar.g(wtb.i6);
            w03 = stbVar.g(wtb.Ji);
            w04 = stbVar.g(wtb.Fi);
            w05 = stbVar.g(wtb.Hi);
        } else {
            w0 = wtb.w0(null, i, false);
            w02 = wtb.w0(null, wtb.h5, false);
            wtb.w0(null, wtb.Aj, false);
            wtb.w0(null, wtb.Ej, false);
            wtb.w0(null, wtb.E8, false);
            wtb.w0(null, wtb.G8, false);
            wtb.w0(null, wtb.i6, false);
            w03 = wtb.w0(null, wtb.Ji, false);
            w04 = wtb.w0(null, wtb.Fi, false);
            w05 = wtb.w0(null, wtb.Hi, false);
        }
        int i2 = w04;
        int i3 = w05;
        int i4 = w02;
        int i5 = w03;
        rfd rfdVar = new rfd(context, stbVar);
        ((ly0) rfdVar.a).u0 = false;
        int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        yi yiVar = new yi(context, stbVar, iArr);
        yiVar.setMinValue(0);
        yiVar.setMaxValue(16);
        yiVar.setTextColor(w0);
        yiVar.setValue(0);
        yiVar.setFormatter(new xg(iArr, (byte) 0));
        zi ziVar = new zi(context, yiVar, (byte) 0);
        ziVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ziVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(qf6.M0(2131753862, null));
        textView.setTextColor(w0);
        zt2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ziVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        aj ajVar = new aj(context, true, true, false, (byte) 0);
        linearLayout.addView(yiVar, sye.l(1.0f, 0, 270));
        ajVar.setPadding(0, 0, 0, 0);
        ajVar.setGravity(17);
        ajVar.setTextColor(i5);
        ajVar.setTextSize(pl.M(14.0f));
        ajVar.setTypeface(pl.o());
        int M = pl.M(8.0f);
        ajVar.setBackgroundDrawable(wtb.i0(M, M, M, M, i2, i3, i3));
        ziVar.addView(ajVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
        ajVar.setText(qf6.M0(2131751391, null));
        yiVar.setOnValueChangedListener(new m0(ajVar, (byte) 15));
        ajVar.setOnClickListener(new kg(iArr, yiVar, pjVar, rfdVar, (byte) 1));
        ly0 ly0Var = (ly0) rfdVar.a;
        ly0Var.N = ziVar;
        ly0Var.show();
        ly0Var.o0(i4);
        ly0Var.H(i4);
    }

    public static void k0(Context context, stb stbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
        TLObject b2 = ah7.s1(i).b2(j);
        LinearLayout i2 = ep9.i(context, 1);
        i2.addView(new qza(context, starGift, b2), sye.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(context);
        uub.X(textView, wtb.j5, stbVar);
        textView.setTextSize(1, 16.0f);
        ep9.q(null, null, 2131749357, new Object[]{vh3.G(null, null, b2)}, textView);
        i2.addView(textView, sye.t(-1, -2, 48, 24, 0, 24, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        alertDialog$Builder.n(i2);
        alertDialog$Builder.j(qf6.M0(2131749358, null), new be(runnable, (byte) 1));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    public static rfd l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, qic qicVar, Runnable runnable, boolean z, boolean z2, stb stbVar) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        rfd rfdVar = new rfd(context, stbVar);
        ((ly0) rfdVar.a).u0 = false;
        fv7 fv7Var = new fv7(context, stbVar);
        fv7Var.setTextOffset(pl.M(10.0f));
        fv7Var.setItemCount(5);
        fv7 fv7Var2 = new fv7(context, stbVar);
        fv7Var2.setItemCount(5);
        fv7Var2.setTextOffset(-pl.M(10.0f));
        fv7 fv7Var3 = new fv7(context, stbVar);
        fv7Var3.setItemCount(5);
        fv7Var3.setTextOffset(-pl.M(24.0f));
        qi qiVar = new qi(context, fv7Var, fv7Var2, fv7Var3);
        qiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        qiVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        zt2.t(textView, wtb.j5, stbVar, 1, 20.0f);
        frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        qiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1) - 149;
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i4 = calendar.get(5);
        int i5 = calendar.get(2);
        int i6 = calendar.get(1);
        int i7 = i6 + 1;
        fe feVar = new fe(fv7Var3, i7, fv7Var, fv7Var2, i6, i5, i4);
        System.currentTimeMillis();
        TextView textView2 = new TextView(context);
        linearLayout.addView(fv7Var, sye.l(0.25f, 0, 270));
        fv7Var.setMinValue(1);
        fv7Var.setMaxValue(31);
        fv7Var.setWrapSelectorWheel(false);
        fv7Var.setFormatter(new e((byte) 16));
        m0 m0Var = new m0(feVar, (byte) 9);
        fv7Var.setOnScrollListener(m0Var);
        fv7Var2.setMinValue(0);
        fv7Var2.setMaxValue(11);
        fv7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(fv7Var2, sye.l(0.5f, 0, 270));
        fv7Var2.setFormatter(new e((byte) 17));
        fv7Var2.setOnScrollListener(m0Var);
        fv7Var3.setMinValue(i3);
        fv7Var3.setMaxValue(i7);
        fv7Var3.setWrapSelectorWheel(false);
        fv7Var3.setFormatter(new ge(i7, (byte) 0));
        linearLayout.addView(fv7Var3, sye.l(0.25f, 0, 270));
        fv7Var3.setOnScrollListener(m0Var);
        if (tL_birthday != null) {
            fv7Var.setValue(tL_birthday.day);
            fv7Var2.setValue(tL_birthday.month - 1);
            if ((tL_birthday.flags & 1) != 0) {
                fv7Var3.setValue(tL_birthday.year);
            } else {
                fv7Var3.setValue(i7);
            }
        } else {
            fv7Var.setValue(calendar.get(5));
            fv7Var2.setValue(calendar.get(2));
            fv7Var3.setValue(i7);
        }
        feVar.run();
        if (runnable != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            oa6 oa6Var = new oa6(context, null);
            oa6Var.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
            oa6Var.setTextSize(1, 13.0f);
            uub.X(oa6Var, wtb.q5, stbVar);
            uub.G(oa6Var, wtb.Xc, stbVar);
            oa6Var.setGravity(17);
            frameLayout2.addView(oa6Var, sye.e(-2, -2, 17));
            qiVar.addView(frameLayout2, sye.o(-1, -2));
            int i8 = ygc.t0;
            he heVar = new he(i8, oa6Var, (byte) 0);
            heVar.run();
            es7.f(i8).h(frameLayout2, es7.k0, new kg2(heVar, (byte) 3));
            jx2.r(i8).D(false);
        }
        if (z) {
            b61 b61Var = new b61(stbVar, context, false);
            b61Var.i(qf6.M0(2131751627, null), false, true);
            b61Var.setOnClickListener(new ie(fv7Var3, i7, feVar, (byte) 0));
            qiVar.addView(b61Var, sye.t(-1, 48, 83, 16, 15, 16, 4));
        }
        textView2.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        textView2.setGravity(17);
        uub.X(textView2, wtb.Ji, stbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        textView2.setText(str2);
        int M = pl.M(24.0f);
        int i9 = wtb.Fi;
        int v0 = wtb.v0(i9, stbVar);
        int i10 = wtb.Hi;
        int v02 = wtb.v0(i10, stbVar);
        fg0 i0 = wtb.i0(M, M, M, M, v0, v02, v02);
        qub M2 = uub.M(i9);
        qub M3 = uub.M(i10);
        textView2.setBackground(i0);
        uub.j(textView2, i0, M2, M3, stbVar);
        d5f.b(textView2, 0.02f, 1.2f);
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
        qiVar.addView(textView2, sye.t(-1, 48, 83, 16, i, 16, i2));
        textView2.setOnClickListener(new je(fv7Var, fv7Var2, fv7Var3, i7, rfdVar, qicVar));
        if (z2) {
            b61 b61Var2 = new b61(stbVar, context, false);
            b61Var2.i(qf6.M0(2131753700, null), false, true);
            b61Var2.f();
            b61Var2.setOnClickListener(new t(rfdVar, qicVar, (byte) 12));
            qiVar.addView(b61Var2, sye.t(-1, 48, 83, 16, 4, 16, 16));
        }
        ((ly0) rfdVar.a).N = qiVar;
        return rfdVar;
    }

    public static void l0(Context context, stb stbVar, String str, boolean z, final jic jicVar) {
        int i;
        if (!pl.E1(context)) {
            return;
        }
        final qd[] qdVarArr = new qd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        String M0 = qf6.M0(2131747493, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 14.0f);
        int i2 = wtb.j5;
        uub.X(textView, i2, stbVar);
        textView.setGravity(17);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(pl.M(14.0f), pl.M(12.0f), pl.M(14.0f), pl.M(12.0f));
        ShapeDrawable b0 = wtb.b0(pl.M(22.0f), wtb.p1(0.06f, wtb.v0(i2, stbVar)));
        qub K = uub.K(0.06f, i2);
        textView.setBackground(b0);
        uub.j(textView, b0, K, null, stbVar);
        final ji2 ji2Var = new ji2(1, stbVar, context);
        ji2Var.setMultiline(true);
        ji2Var.getTextView().getLayoutParams().width = -1;
        ji2Var.getTextView().setSingleLine(false);
        ji2Var.getTextView().setMaxLines(3);
        ji2Var.getTextView().setTextSize(1, 16.0f);
        if (z) {
            i = 2131752850;
        } else {
            i = 2131752849;
        }
        ji2Var.e(qf6.M0(i, null), "", false, false, false);
        ji2Var.setOnClickListener(new yd(ji2Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView, sye.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
        linearLayout.addView(ji2Var, sye.t(-1, -2, 3, 8, 6, 8, 4));
        alertDialog$Builder.n(linearLayout);
        qdVar.a = Math.min(pl.M(320.0f), (pl.q.x * 85) / 100);
        alertDialog$Builder.j(qf6.M0(2131747531, null), new nd() {
            @Override
            public final void n(qd qdVar2, int i3) {
                byte b = r4;
                qd[] qdVarArr2 = qdVarArr;
                ji2 ji2Var2 = ji2Var;
                jic jicVar2 = jicVar;
                switch (b) {
                    case 0:
                        jicVar2.a(Boolean.TRUE, Boolean.valueOf(ji2Var2.b()));
                        qd qdVar3 = qdVarArr2[0];
                        if (qdVar3 != null) {
                            qdVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        jicVar2.a(Boolean.FALSE, Boolean.valueOf(ji2Var2.b()));
                        qd qdVar4 = qdVarArr2[0];
                        if (qdVar4 != null) {
                            qdVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        alertDialog$Builder.g(qf6.M0(2131752562, null), new nd() {
            @Override
            public final void n(qd qdVar2, int i3) {
                byte b = r4;
                qd[] qdVarArr2 = qdVarArr;
                ji2 ji2Var2 = ji2Var;
                jic jicVar2 = jicVar;
                switch (b) {
                    case 0:
                        jicVar2.a(Boolean.TRUE, Boolean.valueOf(ji2Var2.b()));
                        qd qdVar3 = qdVarArr2[0];
                        if (qdVar3 != null) {
                            qdVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        jicVar2.a(Boolean.FALSE, Boolean.valueOf(ji2Var2.b()));
                        qd qdVar4 = qdVarArr2[0];
                        if (qdVar4 != null) {
                            qdVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        qdVarArr[0] = alertDialog$Builder.o();
    }

    public static void m(org.telegram.ui.ActionBar.e r30, java.util.concurrent.atomic.AtomicBoolean r31, org.telegram.tgnet.TLRPC.User r32, java.lang.Runnable r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj.m(org.telegram.ui.ActionBar.e, java.util.concurrent.atomic.AtomicBoolean, org.telegram.tgnet.TLRPC$User, java.lang.Runnable):void");
    }

    public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, k11 k11Var, TLRPC.WebPage webPage, stb stbVar) {
        String scheme;
        boolean z5;
        boolean z6;
        if (!pl.E1(context)) {
            return;
        }
        if (str == null) {
            scheme = null;
        } else {
            scheme = Uri.parse(str).getScheme();
        }
        if (!l11.h(str) && z3 && !"mailto".equalsIgnoreCase(scheme)) {
            String d = l11.d(str, z);
            ig2 ig2Var = new ig2(context, str, j, z2, k11Var);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
            String M0 = qf6.M0(2131747493, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            TextView textView = new TextView(context);
            textView.setText(d);
            textView.setTextSize(1, 14.0f);
            int i = wtb.j5;
            uub.X(textView, i, stbVar);
            textView.setGravity(17);
            textView.setMaxLines(5);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(pl.M(14.0f), pl.M(12.0f), pl.M(14.0f), pl.M(12.0f));
            ShapeDrawable b0 = wtb.b0(pl.M(22.0f), wtb.p1(0.06f, wtb.v0(i, stbVar)));
            qub K = uub.K(0.06f, i);
            textView.setBackground(b0);
            uub.j(textView, b0, K, null, stbVar);
            LinearLayout i2 = ep9.i(context, 1);
            i2.addView(textView, sye.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
            int i3 = q4d.f;
            if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                q4d q4dVar = new q4d(context, stbVar);
                q4dVar.setWebPage(webPage);
                i2.addView(q4dVar, sye.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
            }
            alertDialog$Builder.n(i2);
            qdVar.a = Math.min(pl.M(320.0f), (pl.q.x * 85) / 100);
            alertDialog$Builder.j(qf6.M0(2131747531, null), new m0(ig2Var, (byte) 16));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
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
        l11.t(context, parse, z5, z2, z6, k11Var, null, false, true, false, false);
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
        oa6 oa6Var = new oa6(context, null);
        es7.i(oa6Var);
        uub.X(oa6Var, wtb.j5, null);
        uub.G(oa6Var, wtb.Xc, null);
        oa6Var.setTextSize(1, 16.0f);
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        oa6Var.setGravity(i | 48);
        FrameLayout frameLayout = new FrameLayout(context);
        qd qdVar = alertDialog$Builder.a;
        qdVar.H = (byte) 6;
        alertDialog$Builder.n(frameLayout);
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.s(pl.M(18.0f));
        bf0 bf0Var = new bf0(context);
        bf0Var.setRoundRadius(pl.M(20.0f));
        if (qf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(bf0Var, sye.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        ura uraVar = new ura(context);
        uub.W(uraVar, wtb.E8, null);
        uraVar.setTextSize(20);
        uraVar.setTypeface(pl.o());
        if (qf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        uraVar.setGravity(i3 | 16);
        uraVar.setEllipsizeByGradient(true);
        uraVar.l(user.first_name, false);
        if (user.scam) {
            uraVar.i(wtb.f1);
        } else if (user.fake) {
            uraVar.i(wtb.g1);
        } else if (user.verified) {
            Drawable e = a10.e(context, 2131232819);
            int i11 = wtb.z9;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            uub.x(uraVar, e, i11, null, mode);
            Drawable e2 = a10.e(context, 2131232820);
            uub.x(uraVar, e2, wtb.A9, null, mode);
            uraVar.i(new qo2(e, e2));
        }
        TextView textView = new TextView(context);
        uub.X(textView, wtb.m5, null);
        op8.w(textView, 1, 14.0f, 1, 1);
        textView.setSingleLine(true);
        if (qf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new ae(user, eVar, alertDialog$Builder, (byte) 0));
        SpannableString valueOf = SpannableString.valueOf(qf6.M0(2131748078, null).concat("  "));
        no2 no2Var = new no2(2131230878, 0);
        no2Var.n = 1;
        no2Var.c(pl.M(10.0f));
        valueOf.setSpan(no2Var, valueOf.length() - 1, valueOf.length(), 33);
        textView.setText(valueOf);
        boolean z = qf6.a0;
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
        frameLayout.addView(uraVar, sye.d(-1, -2.0f, i12, f, 0.0f, i7, 0.0f));
        boolean z2 = qf6.a0;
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
        frameLayout.addView(textView, sye.d(-1, -2.0f, i14, f2, 24.0f, i13, 0.0f));
        if (qf6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        frameLayout.addView(oa6Var, sye.d(-2, -2.0f, i10 | 48, 24.0f, 57.0f, 24.0f, 1.0f));
        if (mhc.B(user)) {
            pc0Var.p = 0.8f;
            pc0Var.f(12);
            r5 = 0;
            bf0Var.n(null, null, pc0Var, user);
        } else {
            r5 = 0;
            pc0Var.p = 1.0f;
            eVar.getCurrentAccount();
            pc0Var.q(user);
            bf0Var.g(user, pc0Var);
        }
        alertDialog$Builder.j(qf6.M0(2131744555, r5), new be(runnable, (byte) 0));
        alertDialog$Builder.g(qf6.M0(2131752562, r5), r5);
        eVar.showDialog(qdVar, false, new ce(runnable2, (byte) 0));
        oa6Var.setText(pl.P2(qf6.M0(2131752869, r5), -1, 0, new de(qdVar, context, (byte) 0), r5));
    }

    public static void n0(e eVar, String str, boolean z, boolean z2) {
        o0(eVar, str, z, true, z2, false, null, null, null);
    }

    public static rfd o(Activity activity, ij7 ij7Var, stb stbVar) {
        if (activity == null) {
            return null;
        }
        rfd rfdVar = new rfd(activity, stbVar);
        ((ly0) rfdVar.a).u0 = false;
        fv7 fv7Var = new fv7(activity, stbVar);
        fv7Var.setTextOffset(pl.M(10.0f));
        fv7Var.setItemCount(5);
        fv7 fv7Var2 = new fv7(activity, stbVar);
        fv7Var2.setItemCount(5);
        fv7Var2.setTextOffset(-pl.M(10.0f));
        fv7 fv7Var3 = new fv7(activity, stbVar);
        fv7Var3.setItemCount(5);
        fv7Var3.setTextOffset(-pl.M(24.0f));
        ii iiVar = new ii(activity, fv7Var, fv7Var2, fv7Var3, (byte) 6);
        iiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        iiVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(activity);
        textView.setText(qf6.M0(2131752089, null));
        zt2.t(textView, wtb.j5, stbVar, 1, 20.0f);
        frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 10));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        iiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        System.currentTimeMillis();
        xb xbVar = new xb(activity, (byte) 7);
        linearLayout.addView(fv7Var, sye.l(0.25f, 0, 270));
        fv7Var.setMinValue(1);
        fv7Var.setMaxValue(31);
        fv7Var.setWrapSelectorWheel(false);
        fv7Var.setFormatter(new jg((byte) 11));
        zf zfVar = new zf(fv7Var, fv7Var2, fv7Var3, (byte) 2);
        fv7Var.setOnValueChangedListener(zfVar);
        fv7Var2.setMinValue(0);
        fv7Var2.setMaxValue(11);
        fv7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(fv7Var2, sye.l(0.5f, 0, 270));
        fv7Var2.setFormatter(new jg((byte) 12));
        fv7Var2.setOnValueChangedListener(zfVar);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(1);
        fv7Var3.setMinValue(i);
        fv7Var3.setMaxValue(i2);
        fv7Var3.setWrapSelectorWheel(false);
        fv7Var3.setFormatter(new jg((byte) 13));
        linearLayout.addView(fv7Var3, sye.l(0.25f, 0, 270));
        fv7Var3.setOnValueChangedListener(zfVar);
        fv7Var.setValue(31);
        fv7Var2.setValue(12);
        fv7Var3.setValue(i2);
        b(fv7Var, fv7Var2, fv7Var3);
        xbVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        xbVar.setGravity(17);
        uub.X(xbVar, wtb.Ji, stbVar);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(pl.o());
        xbVar.setText(qf6.M0(2131748811, null));
        int M = pl.M(8.0f);
        int i3 = wtb.Fi;
        int v0 = wtb.v0(i3, stbVar);
        int i4 = wtb.Hi;
        int v02 = wtb.v0(i4, stbVar);
        fg0 i0 = wtb.i0(M, M, M, M, v0, v02, v02);
        qub M2 = uub.M(i3);
        qub M3 = uub.M(i4);
        xbVar.setBackground(i0);
        uub.j(xbVar, i0, M2, M3, stbVar);
        iiVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
        xbVar.setOnClickListener(new fg(fv7Var, fv7Var2, fv7Var3, calendar, ij7Var, rfdVar, (byte) 2));
        ((ly0) rfdVar.a).N = iiVar;
        return rfdVar;
    }

    public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, k11 k11Var, TLRPC.WebPage webPage, stb stbVar) {
        long j;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (eVar instanceof cw1) {
                j = ((cw1) eVar).y8;
            } else {
                j = 0;
            }
            m0(eVar.getParentActivity(), str, z, z2, z3, z4, j, k11Var, webPage, stbVar);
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
        if (eVar.getParentActivity() != null && user != null && !mhc.z(user) && ygc.h(eVar.getCurrentAccount()).e() != user.id) {
            eVar.getCurrentAccount();
            Activity parentActivity = eVar.getParentActivity();
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            if (z) {
                M0 = qf6.M0(2131743247, null);
                a0 = qf6.a0("VideoCallAlert", null, 2131743248, mhc.r(user));
            } else {
                M0 = qf6.M0(2131752604, null);
                a0 = qf6.a0("CallAlert", null, 2131752605, mhc.r(user));
            }
            TextView textView = new TextView(parentActivity);
            es7.i(textView);
            uub.X(textView, wtb.j5, null);
            textView.setTextSize(1, 16.0f);
            int i6 = 3;
            if (qf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(pl.U2(a0));
            pc0 pc0Var = new pc0((stb) null);
            pc0Var.s(pl.M(12.0f));
            pc0Var.p = 1.0f;
            eVar.getCurrentAccount();
            pc0Var.q(user);
            bf0 bf0Var = new bf0(parentActivity);
            bf0Var.setRoundRadius(pl.M(20.0f));
            bf0Var.g(user, pc0Var);
            if (qf6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            frameLayout.addView(bf0Var, sye.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            zt2.t(textView2, wtb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            if (qf6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(M0);
            boolean z2 = qf6.a0;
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
            frameLayout.addView(textView2, sye.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
            if (qf6.a0) {
                i6 = 5;
            }
            frameLayout.addView(textView, sye.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(qf6.M0(2131752607, null), new jh(eVar, user, z, (byte) 0));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            eVar.showDialog(alertDialog$Builder.a);
        }
    }

    public static void p0(Activity activity, int i, Runnable runnable, boolean z, stb stbVar) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = ah7.s1(i).i3;
        if ((i2 & 1) != 0) {
            a10.s(null, 2131748429, arrayList, 0, arrayList2);
        }
        if ((i2 & 2) != 0) {
            a10.s(null, 2131748431, arrayList, 1, arrayList2);
        }
        if ((i2 & 4) != 0) {
            a10.s(null, 2131748427, arrayList, 3, arrayList2);
        }
        arrayList.add(qf6.M0(2131748430, null));
        arrayList2.add(2);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        alertDialog$Builder.a.S = qf6.M0(2131748428, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            t79 t79Var = new t79(activity, stbVar);
            t79Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
            t79Var.setTag(Integer.valueOf(i3));
            a(t79Var, wtb.g7, wtb.E5, null);
            CharSequence charSequence = (CharSequence) arrayList.get(i3);
            if (mka.k0 == ((Integer) arrayList2.get(i3)).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            t79Var.b(charSequence, z2);
            int i4 = wtb.i6;
            fg0 f0 = wtb.f0(wtb.w0(null, i4, false), 2, -1);
            qub M = uub.M(i4);
            t79Var.setBackground(f0);
            uub.j(t79Var, f0, null, M, null);
            linearLayout.addView(t79Var);
            t79Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, (byte) 2));
        }
        if (!z) {
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        }
        qd o = alertDialog$Builder.o();
        if (z) {
            o.setCanceledOnTouchOutside(false);
        }
    }

    public static void q(org.telegram.ui.ActionBar.e r32, int r33, org.telegram.tgnet.TLRPC.User r34, org.telegram.tgnet.TLRPC.Chat r35, boolean r36, defpackage.gj7 r37, defpackage.stb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj.q(org.telegram.ui.ActionBar.e, int, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, gj7, stb):void");
    }

    public static void q0(int i, stb stbVar, e eVar) {
        if (i != 0 && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, eVar.getParentActivity());
            String M0 = qf6.M0(2131743554, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            if (i == 1) {
                qdVar.U = qf6.M0(2131751044, null);
            } else if (i == 2) {
                qdVar.U = qf6.M0(2131751056, null);
            } else if (i == 3) {
                qdVar.U = qf6.M0(2131751050, null);
            } else if (i == 4) {
                qdVar.U = qf6.M0(2131751043, null);
            } else if (i == 5) {
                qdVar.U = qf6.M0(2131751055, null);
            } else if (i == 6) {
                qdVar.U = qf6.M0(2131751049, null);
            } else if (i == 7) {
                qdVar.U = qf6.M0(2131751047, null);
            } else if (i == 8) {
                qdVar.U = qf6.M0(2131751048, null);
            } else if (i == 9) {
                qdVar.U = qf6.M0(2131751039, null);
            } else if (i == 10) {
                qdVar.U = qf6.M0(2131751051, null);
            } else if (i == 11) {
                qdVar.U = qf6.M0(2131751040, null);
            } else if (i == 12) {
                qdVar.U = qf6.M0(2131751052, null);
            } else if (i == 13) {
                qdVar.U = qf6.M0(2131751037, null);
            } else if (i == 14) {
                qdVar.U = qf6.M0(2131751038, null);
            } else if (i == 15) {
                qdVar.U = qf6.M0(2131751045, null);
            } else if (i == 16) {
                qdVar.U = qf6.M0(2131751046, null);
            } else if (i == 17) {
                qdVar.U = qf6.M0(2131751057, null);
            } else if (i == 18) {
                qdVar.U = qf6.M0(2131751058, null);
            } else if (i == 19) {
                qdVar.U = qf6.M0(2131751053, null);
            } else if (i == 20) {
                qdVar.U = qf6.M0(2131751054, null);
            } else if (i == 21) {
                qdVar.U = qf6.M0(2131751041, null);
            } else if (i == 22) {
                qdVar.U = qf6.M0(2131751042, null);
            }
            alertDialog$Builder.j(qf6.M0(2131747545, null), null);
            eVar.showDialog(qdVar, true, null);
        }
    }

    public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, gj7 gj7Var) {
        stb stbVar;
        if (eVar != null) {
            stbVar = eVar.getResourceProvider();
        } else {
            stbVar = null;
        }
        s(eVar, z, false, chat, user, z2, z3, z4, z5, gj7Var, stbVar);
    }

    public static qd r0(e eVar, String str, String str2, stb stbVar) {
        if (eVar == null) {
            eVar = LaunchActivity.S();
        }
        if (str2 != null && eVar != null && eVar.getParentActivity() != null) {
            qd qdVar = L(eVar.getParentActivity(), str, str2, null, null, stbVar).a;
            eVar.showDialog(qdVar);
            return qdVar;
        }
        return null;
    }

    public static void s(final org.telegram.ui.ActionBar.e r44, final boolean r45, final boolean r46, final org.telegram.tgnet.TLRPC.Chat r47, final org.telegram.tgnet.TLRPC.User r48, final boolean r49, final boolean r50, boolean r51, final boolean r52, final defpackage.gj7 r53, final defpackage.stb r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj.s(org.telegram.ui.ActionBar.e, boolean, boolean, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User, boolean, boolean, boolean, boolean, gj7, stb):void");
    }

    public static qd s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
        TextView textView;
        qd M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
        eVar.showDialog(M);
        if (z && (textView = (TextView) M.c(-1)) != null) {
            uub.X(textView, wtb.q7, null);
        }
        return M;
    }

    public static qd t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, stb stbVar) {
        int i2;
        boolean z;
        SharedPreferences sharedPreferences = ah7.s1(ygc.t0).Z3;
        final String p = fu7.p(j, j2, false);
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            if (sharedPreferences.contains("color_" + p)) {
                i2 = x07.g("color_", p, sharedPreferences, -16776961);
            } else if (vh3.y(j)) {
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
        LinearLayout l = zt2.l(activity, 1);
        String[] strArr = {qf6.M0(2131751969, null), qf6.M0(2131751974, null), qf6.M0(2131751963, null), qf6.M0(2131751975, null), qf6.M0(2131751976, null), qf6.M0(2131751977, null), qf6.M0(2131751965, null), qf6.M0(2131751970, null), qf6.M0(2131751964, null)};
        final int[] iArr = {i2};
        for (int i4 = 0; i4 < 9; i4++) {
            t79 t79Var = new t79(activity, stbVar);
            t79Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
            t79Var.setTag(Integer.valueOf(i4));
            int i5 = wqb.e[i4];
            t79Var.a(i5, i5);
            String str = strArr[i4];
            if (i2 == wqb.f[i4]) {
                z = true;
            } else {
                z = false;
            }
            t79Var.b(str, z);
            l.addView(t79Var);
            t79Var.setOnClickListener(new vf(l, iArr));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        String M0 = qf6.M0(2131748732, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(qf6.M0(2131745262, null), new nd() {
            @Override
            public final void n(qd qdVar2, int i6) {
                SharedPreferences.Editor edit = ah7.s1(ygc.t0).Z3.edit();
                long j3 = j;
                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                int[] iArr2 = iArr;
                if (i7 != 0) {
                    edit.putInt(a10.i("color_", p), iArr2[0]);
                    fu7.n(ygc.t0).f(j3, j2);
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
                    fu7.n(ygc.t0).g(i8);
                }
                edit.commit();
                runnable.run();
            }
        });
        alertDialog$Builder.h(qf6.M0(2131748731, null), new tf(j, i, runnable, (byte) 1));
        if (i3 != 0) {
            alertDialog$Builder.g(qf6.M0(2131751557, null), new o(p, runnable, (byte) 5));
        }
        return qdVar;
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
        String M0 = qf6.M0(2131751745, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.a0("ContactNotRegistered", null, 2131751746, jx2.m(0, str, str2));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.j(qf6.M0(2131748920, null), new hf((byte) 0, str3, eVar));
        eVar.showDialog(qdVar);
    }

    public static qd u0(Context context, String str, boolean z) {
        if (context == null || str == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = qf6.M0(2131689472, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = str;
        alertDialog$Builder.j(qf6.M0(2131747545, null), null);
        if (z) {
            alertDialog$Builder.g(qf6.M0(2131743459, null), new yg(context, (byte) 1));
        }
        return alertDialog$Builder.o();
    }

    public static AlertDialog$Builder v(Activity activity, final ij7 ij7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        int i = wtb.L5;
        alertDialog$Builder.l(2131624120, 72, wtb.w0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.a.U = pl.U2(qf6.M0(2131751731, null));
        alertDialog$Builder.j(qf6.M0(2131751730, null), new nd() {
            @Override
            public final void n(qd qdVar, int i2) {
                byte b = r2;
                ij7 ij7Var2 = ij7Var;
                switch (b) {
                    case 0:
                        ij7Var2.a(1);
                        return;
                    default:
                        ij7Var2.a(0);
                        return;
                }
            }
        });
        alertDialog$Builder.g(qf6.M0(2131751729, null), new nd() {
            @Override
            public final void n(qd qdVar, int i2) {
                byte b = r2;
                ij7 ij7Var2 = ij7Var;
                switch (b) {
                    case 0:
                        ij7Var2.a(1);
                        return;
                    default:
                        ij7Var2.a(0);
                        return;
                }
            }
        });
        return alertDialog$Builder;
    }

    public static void v0(fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, fv7Var2.getValue());
        calendar.set(1, fv7Var3.getValue());
        fv7Var.setMinValue(1);
        fv7Var.setMaxValue(calendar.getActualMaximum(5));
    }

    public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, kf kfVar) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        final fv7 fv7Var = new fv7(context, null);
        final fv7 fv7Var2 = new fv7(context, null);
        final fv7 fv7Var3 = new fv7(context, null);
        linearLayout.addView(fv7Var2, sye.l(0.3f, 0, -2));
        fv7Var2.setOnScrollListener(new cv7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                fv7 fv7Var4 = fv7Var3;
                fv7 fv7Var5 = fv7Var;
                fv7 fv7Var6 = fv7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            rj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            rj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            rj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        fv7Var.setMinValue(0);
        fv7Var.setMaxValue(11);
        linearLayout.addView(fv7Var, sye.l(0.3f, 0, -2));
        fv7Var.setFormatter(new e((byte) 22));
        fv7Var.setOnValueChangedListener(new zf(fv7Var2, fv7Var, fv7Var3, (byte) 0));
        fv7Var.setOnScrollListener(new cv7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                fv7 fv7Var4 = fv7Var3;
                fv7 fv7Var5 = fv7Var;
                fv7 fv7Var6 = fv7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            rj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            rj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            rj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        fv7Var3.setMinValue(i + i7);
        fv7Var3.setMaxValue(i2 + i7);
        fv7Var3.setValue(i7 + i3);
        linearLayout.addView(fv7Var3, sye.l(0.4f, 0, -2));
        fv7Var3.setOnValueChangedListener(new zf(fv7Var2, fv7Var, fv7Var3, (byte) 1));
        fv7Var3.setOnScrollListener(new cv7() {
            @Override
            public final void b(int i72) {
                byte b = r5;
                fv7 fv7Var4 = fv7Var3;
                fv7 fv7Var5 = fv7Var;
                fv7 fv7Var6 = fv7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i72 == 0) {
                            rj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i72 == 0) {
                            rj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i72 == 0) {
                            rj.d(fv7Var6, fv7Var5, fv7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        v0(fv7Var2, fv7Var, fv7Var3);
        if (z) {
            d(fv7Var2, fv7Var, fv7Var3);
        }
        if (i4 != -1) {
            fv7Var2.setValue(i4);
            fv7Var.setValue(i5);
            fv7Var3.setValue(i6);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(qf6.M0(2131745262, null), new ag(z, fv7Var2, fv7Var, fv7Var3, kfVar));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        return alertDialog$Builder;
    }

    public static void x(Context context, String str, String str2, long j, pj pjVar) {
        if (context == null) {
            return;
        }
        int w0 = wtb.w0(null, wtb.j5, false);
        int w02 = wtb.w0(null, wtb.h5, false);
        wtb.w0(null, wtb.Aj, false);
        wtb.w0(null, wtb.Ej, false);
        wtb.w0(null, wtb.E8, false);
        wtb.w0(null, wtb.G8, false);
        wtb.w0(null, wtb.i6, false);
        int w03 = wtb.w0(null, wtb.Ji, false);
        int w04 = wtb.w0(null, wtb.Fi, false);
        int w05 = wtb.w0(null, wtb.Hi, false);
        rfd rfdVar = new rfd(context, null);
        ((ly0) rfdVar.a).u0 = false;
        fv7 fv7Var = new fv7(context, null);
        fv7Var.setTextColor(w0);
        fv7Var.setTextOffset(pl.M(10.0f));
        fv7Var.setItemCount(5);
        fv7 fv7Var2 = new fv7(context, null);
        fv7Var2.setItemCount(5);
        fv7Var2.setTextColor(w0);
        fv7Var2.setTextOffset(-pl.M(10.0f));
        fv7 fv7Var3 = new fv7(context, null);
        fv7Var3.setItemCount(5);
        fv7Var3.setTextColor(w0);
        fv7Var3.setTextOffset(-pl.M(34.0f));
        fv7 fv7Var4 = fv7Var;
        ii iiVar = new ii(context, fv7Var4, fv7Var2, fv7Var3, (byte) 2);
        iiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        iiVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(w0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new p8((byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        iiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        xb xbVar = new xb(context, (byte) 2);
        linearLayout.addView(fv7Var4, sye.l(0.5f, 0, 270));
        fv7Var4.setMinValue(0);
        fv7Var4.setMaxValue(365);
        fv7Var4.setWrapSelectorWheel(false);
        fv7Var4.setFormatter(new e((byte) 25));
        qe qeVar = new qe(fv7Var4, fv7Var2, fv7Var3, (byte) 1);
        fv7Var4.setOnValueChangedListener(qeVar);
        fv7Var2.setMinValue(0);
        fv7Var2.setMaxValue(23);
        linearLayout.addView(fv7Var2, sye.l(0.2f, 0, 270));
        fv7Var2.setFormatter(new e((byte) 26));
        fv7Var2.setOnValueChangedListener(qeVar);
        fv7Var3.setMinValue(0);
        fv7Var3.setMaxValue(59);
        fv7Var3.setValue(0);
        fv7Var3.setFormatter(new e((byte) 27));
        linearLayout.addView(fv7Var3, sye.l(0.3f, 0, 270));
        fv7Var3.setOnValueChangedListener(qeVar);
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
                fv7Var3.setValue(calendar.get(12));
                fv7Var2.setValue(calendar.get(11));
                fv7Var4 = fv7Var4;
                fv7Var4.setValue(timeInMillis);
            } else {
                fv7Var4 = fv7Var4;
            }
        }
        g(null, null, 0L, 0L, 0, fv7Var4, fv7Var2, fv7Var3);
        xbVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        xbVar.setGravity(17);
        xbVar.setTextColor(w03);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setTypeface(pl.o());
        int M = pl.M(8.0f);
        xbVar.setBackgroundDrawable(wtb.i0(M, M, M, M, w04, w05, w05));
        xbVar.setText(str2);
        iiVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
        xbVar.setOnClickListener(new fg(fv7Var4, fv7Var2, fv7Var3, calendar, pjVar, rfdVar, (byte) 0));
        ly0 ly0Var = (ly0) rfdVar.a;
        ly0Var.N = iiVar;
        ly0Var.show();
        ly0Var.o0(w02);
        ly0Var.H(w02);
    }

    public static void y(final org.telegram.ui.ActionBar.e r44, final org.telegram.tgnet.TLRPC.User r45, final org.telegram.tgnet.TLRPC.Chat r46, final org.telegram.tgnet.TLRPC.EncryptedChat r47, final org.telegram.tgnet.TLRPC.ChatFull r48, final long r49, final defpackage.u87 r51, final android.util.SparseArray[] r52, final defpackage.p87 r53, final int r54, final int r55, org.telegram.tgnet.TLRPC.ChannelParticipant[] r56, final java.lang.Runnable r57, final defpackage.jn1 r58, final defpackage.stb r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj.y(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, org.telegram.tgnet.TLRPC$ChatFull, long, u87, android.util.SparseArray[], p87, int, int, org.telegram.tgnet.TLRPC$ChannelParticipant[], java.lang.Runnable, jn1, stb):void");
    }

    public static qd z(LaunchActivity launchActivity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
        String M0 = qf6.M0(2131748460, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131748461, null);
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.j(qf6.M0(2131748463, null), new xd(launchActivity, (byte) 2));
        return qdVar;
    }
}
