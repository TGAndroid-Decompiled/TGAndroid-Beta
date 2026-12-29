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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public abstract class qk {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static ze A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder X2 = nm.X2(fj6.M0(2131746836, null));
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = X2;
        int i = yle.F5;
        alertDialog$Builder.l(2131624140, 72, yle.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(fj6.M0(2131746832, null), new hg(activity, (byte) 0));
        alertDialog$Builder.g(fj6.M0(2131751695, null), null);
        return zeVar;
    }

    public static ze B(Activity activity, boolean z, k2d k2dVar, vm7 vm7Var, ule uleVar) {
        int i;
        int i2;
        int v0;
        boolean z2;
        int[] iArr = new int[1];
        String[] strArr = {fj6.M0(2131745140, null), fj6.M0(2131745139, null), fj6.M0(2131745138, null), fj6.M0(2131745137, null)};
        LinearLayout m = sh4.m(activity, 1);
        m.setPadding(0, 0, 0, nm.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(fj6.M0(2131748480, null));
        } else if (k2dVar != null) {
            textView.setText(fj6.a0(null, null, 2131748477, faf.k(k2dVar, true)));
        } else {
            textView.setText(fj6.M0(2131748478, null));
        }
        ane.X(textView, yle.d5, uleVar);
        textView.setTextSize(1, 16.0f);
        int i3 = 3;
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (fj6.a0) {
            i3 = 5;
        }
        int i4 = i3 | 48;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        m.addView(textView, euh.t(-2, -2, i4, 24, i2, 24, 8));
        for (int i5 = 0; i5 < 4; i5++) {
            qc9 qc9Var = new qc9(activity, uleVar);
            qc9Var.d = (byte) 42;
            qc9Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            qc9Var.setTag(Integer.valueOf(i5));
            a(qc9Var, yle.a7, yle.y5, uleVar);
            String str = strArr[i5];
            if (iArr[0] == i5) {
                z2 = true;
            } else {
                z2 = false;
            }
            qc9Var.b(str, z2);
            m.addView(qc9Var);
            qc9Var.setOnClickListener(new eh(iArr, m));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, activity);
        ze zeVar = alertDialog$Builder.a;
        if (z) {
            zeVar.V = fj6.M0(2131748479, null);
        } else {
            int i6 = yle.F5;
            if (uleVar != null) {
                v0 = uleVar.f(i6);
            } else {
                v0 = yle.v0(null, i6, false);
            }
            zeVar.f0 = new roa(activity, 0);
            zeVar.g0 = v0;
            zeVar.h0 = -1;
            if (uleVar == null) {
                alertDialog$Builder.m(i6, null);
            }
        }
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(fj6.M0(2131744982, null), new n(iArr, vm7Var, (byte) 4));
        alertDialog$Builder.h(fj6.M0(2131752532, null), null);
        return zeVar;
    }

    public static dz0 C(final long j, final long j2, final ule uleVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        dz0 j3 = nu8.j(eVar.getParentActivity(), false, 1, uleVar);
        j3.R = fj6.M0(2131747456, null);
        j3.S = true;
        CharSequence[] charSequenceArr = {fj6.a0("MuteFor", null, 2131747913, fj6.G(1, "Hours", new Object[0])), fj6.a0("MuteFor", null, 2131747913, fj6.G(8, "Hours", new Object[0])), fj6.a0("MuteFor", null, 2131747913, fj6.G(2, "Days", new Object[0])), fj6.M0(2131747914, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                int i2;
                if (i == 0) {
                    i2 = 0;
                } else {
                    int i3 = 1;
                    if (i != 1) {
                        i3 = 2;
                        if (i != 2) {
                            i3 = 3;
                        }
                    }
                    i2 = i3;
                }
                dz7.n(t9f.w0).T(j, i2, j2);
                e eVar2 = eVar;
                if (v41.a(eVar2)) {
                    v41.z(eVar2, i2, 0, uleVar).j();
                }
            }
        };
        j3.O = charSequenceArr;
        j3.N = onClickListener;
        return j3;
    }

    public static void D(Context context, ule uleVar, ok okVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = yle.d5;
        if (uleVar != null) {
            v0 = uleVar.f(i);
            v02 = uleVar.f(yle.b5);
            uleVar.f(yle.sj);
            uleVar.f(yle.wj);
            uleVar.f(yle.y8);
            uleVar.f(yle.A8);
            uleVar.f(yle.c6);
            v03 = uleVar.f(yle.Bi);
            v04 = uleVar.f(yle.xi);
            v05 = uleVar.f(yle.zi);
        } else {
            v0 = yle.v0(null, i, false);
            v02 = yle.v0(null, yle.b5, false);
            yle.v0(null, yle.sj, false);
            yle.v0(null, yle.wj, false);
            yle.v0(null, yle.y8, false);
            yle.v0(null, yle.A8, false);
            yle.v0(null, yle.c6, false);
            v03 = yle.v0(null, yle.Bi, false);
            v04 = yle.v0(null, yle.xi, false);
            v05 = yle.v0(null, yle.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        j75 j75Var = new j75(context, uleVar);
        ((dz0) j75Var.b).x0 = false;
        int[] iArr = {30, 60, 120, 180, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        fk fkVar = new fk(context, uleVar, iArr);
        fkVar.setMinValue(0);
        fkVar.setMaxValue(20);
        fkVar.setTextColor(v0);
        fkVar.setValue(0);
        fkVar.setFormatter(new hi(iArr, (byte) 1));
        bk bkVar = new bk(context, fkVar, (byte) 1);
        bkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        bkVar.addView(frameLayout, euh.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131747911, null));
        textView.setTextColor(v0);
        eu2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new q8((byte) 12));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        bkVar.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        yb ybVar = new yb(context, (byte) 10);
        linearLayout.addView(fkVar, euh.l(1.0f, 0, 270));
        fkVar.setOnValueChangedListener(new sh((byte) 19));
        ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        ybVar.setGravity(17);
        ybVar.setTextColor(v03);
        ybVar.setTextSize(1, 14.0f);
        ybVar.setTypeface(nm.o());
        int M = nm.M(8.0f);
        ybVar.setBackgroundDrawable(yle.h0(M, M, M, M, i2, i3, i3));
        ybVar.setText(fj6.M0(2131753820, null));
        bkVar.addView(ybVar, euh.t(-1, 48, 83, 16, 15, 16, 16));
        ybVar.setOnClickListener(new th(iArr, fkVar, okVar, j75Var, (byte) 2));
        dz0 dz0Var = (dz0) j75Var.b;
        dz0Var.Q = bkVar;
        dz0Var.show();
        dz0Var.p0(v02);
        dz0Var.E(v02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        HashMap hashMap = new HashMap();
        int i = yle.F5;
        hashMap.put("info1", Integer.valueOf(yle.v0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(yle.v0(null, i, false)));
        alertDialog$Builder.l(2131624128, 52, yle.v0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        zeVar.a0 = true;
        alertDialog$Builder.j(fj6.M0(2131751964, null), null);
        zeVar.X = str2;
        return alertDialog$Builder;
    }

    public static ze F(Activity activity, long j, final long j2, int i, final Runnable runnable, ule uleVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        boolean z;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = mk7.w1(t9f.w0).c4;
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
            charSequenceArr = new String[]{fj6.M0(2131747412, null), fj6.M0(2131747414, null), fj6.M0(2131747413, null), fj6.M0(2131747415, null), fj6.M0(2131747411, null)};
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
                charSequenceArr2[0] = fj6.M0(2131747414, null);
                charSequenceArr2[1] = fj6.M0(2131747413, null);
                charSequenceArr2[c] = fj6.M0(2131747415, null);
                charSequenceArr2[3] = fj6.M0(2131747411, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = fj6.M0(2131747414, null);
            charSequenceArr22[1] = fj6.M0(2131747413, null);
            charSequenceArr22[c] = fj6.M0(2131747415, null);
            charSequenceArr22[3] = fj6.M0(2131747411, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout m = sh4.m(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, uleVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            qc9 qc9Var = new qc9(activity, uleVar);
            qc9Var.setPadding(nm.M(4.0f), i7, nm.M(4.0f), i7);
            qc9Var.setTag(Integer.valueOf(i8));
            a(qc9Var, yle.a7, yle.y5, uleVar);
            CharSequence charSequence = charSequenceArr[i8];
            if (iArr[i7] == i8) {
                z = 1;
            } else {
                z = i7;
            }
            qc9Var.b(charSequence, z);
            m.addView(qc9Var);
            qc9Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int i9;
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i10 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = mk7.w1(t9f.w0).c4.edit();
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
                        dz7.n(t9f.w0).f(j4, j2);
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
                        dz7.n(t9f.w0).g(i13);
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
        String M0 = fj6.M0(2131747438, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(fj6.M0(2131752532, null), null);
        return zeVar;
    }

    public static void G(int i, long j, y73 y73Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            fi fiVar = new fi(i, j, y73Var, context, photo);
            dz0 dz0Var = new dz0(1, (ule) y73Var, context, true);
            dz0Var.D();
            dz0Var.R = fj6.M0(2131745741, null);
            dz0Var.S = true;
            gi giVar = new gi(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, y73Var, fiVar, (byte) 0);
            dz0Var.O = new CharSequence[]{fj6.M0(2131745750, null), fj6.M0(2131745756, null), fj6.M0(2131745749, null), fj6.M0(2131745758, null), fj6.M0(2131745755, null), fj6.M0(2131745753, null), fj6.M0(2131745752, null), fj6.M0(2131745754, null)};
            dz0Var.P = new int[]{2131232110, 2131232350, 2131232353, 2131232083, 2131232349, 2131232352, 2131232354, 2131232351};
            dz0Var.N = giVar;
            dz0Var.show();
        }
    }

    public static j75 H(final Context context, final long j, long j2, int i, boolean z, final ok okVar, Runnable runnable, nk nkVar, ule uleVar) {
        int i2;
        ViewGroup viewGroup;
        Context context2;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        boolean[] zArr;
        c08 c08Var;
        long j3;
        int i3;
        r7 r7Var;
        boolean[] zArr2;
        long j4;
        int[] iArr;
        String[] strArr;
        FrameLayout frameLayout3;
        boolean[] zArr3;
        int i4;
        int[] iArr2;
        float f;
        int i5;
        ViewGroup viewGroup2;
        float f2;
        final Calendar calendar;
        String[] strArr2;
        FrameLayout frameLayout4;
        r7 r7Var2;
        jg7 jg7Var;
        final r7 r7Var3;
        dz0 dz0Var;
        int i6;
        View view;
        k2d b2;
        h3d h3dVar;
        int i7;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = t9f.h(t9f.w0).e();
        final j75 j75Var = new j75(context, uleVar);
        ((dz0) j75Var.b).x0 = false;
        c08 c08Var2 = new c08(context, uleVar);
        int i8 = nkVar.a;
        int i9 = nkVar.c;
        int i10 = nkVar.b;
        c08Var2.setTextColor(i8);
        c08Var2.setTextOffset(nm.M(10.0f));
        c08Var2.setItemCount(5);
        final ?? c08Var3 = new c08(context, uleVar);
        c08Var3.setWrapSelectorWheel(true);
        c08Var3.setAllItemsCount(24);
        c08Var3.setItemCount(5);
        c08Var3.setTextColor(i8);
        c08Var3.setTextOffset(-nm.M(10.0f));
        final ?? c08Var4 = new c08(context, uleVar);
        c08Var4.setWrapSelectorWheel(true);
        c08Var4.setAllItemsCount(60);
        c08Var4.setItemCount(5);
        c08Var4.setTextColor(i8);
        c08Var4.setTextOffset(-nm.M(34.0f));
        ?? frameLayout5 = new FrameLayout(context);
        ?? ljVar = new lj(context, c08Var2, c08Var3, c08Var4, (byte) 1);
        ljVar.setClipToPadding(false);
        ljVar.setClipChildren(false);
        ljVar.setOrientation(1);
        frameLayout5.addView(ljVar, euh.c(-1.0f, -1));
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout5.addView(frameLayout6, euh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ljVar.addView(frameLayout7, euh.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        if (j == e) {
            i2 = 0;
            textView.setText(fj6.M0(2131745037, null));
        } else {
            i2 = 0;
            textView.setText(fj6.M0(2131745388, null));
        }
        textView.setTextColor(i8);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        frameLayout7.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new q8((byte) 13));
        boolean[] zArr4 = new boolean[1];
        zArr4[i2] = true;
        if (!gj3.D(j) || j == e || (b2 = mk7.w1(t9f.w0).b2(Long.valueOf(j))) == null || b2.bot || (h3dVar = b2.status) == null || h3dVar.expires <= 0) {
            viewGroup = ljVar;
            context2 = context;
            frameLayout = frameLayout7;
            frameLayout2 = frameLayout6;
            zArr = zArr4;
            c08Var = c08Var2;
            j3 = e;
            i3 = -1;
            r7Var = null;
        } else {
            String k = faf.k(b2, true);
            if (k.length() > 10) {
                i7 = i2;
                k = k.substring(i7, 10).concat("…");
            } else {
                i7 = i2;
            }
            String str = k;
            frameLayout2 = frameLayout6;
            zArr = zArr4;
            viewGroup = ljVar;
            c08Var = c08Var2;
            j3 = e;
            i3 = -1;
            r7 r7Var4 = new r7(context, null, 0, nkVar.a, false, uleVar);
            context2 = context;
            r7Var4.setLongClickEnabled(i7);
            r7Var4.setSubMenuOpenSide(2);
            r7Var4.setIcon(2131231253);
            r7Var4.setBackground(yle.d0(i9, 1, -1));
            frameLayout = frameLayout7;
            frameLayout.addView(r7Var4, euh.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            r7Var4.g(1, fj6.a0(null, null, 2131745379, str));
            r7Var4.setContentDescription(fj6.M0(2131754834, null));
            r7Var = r7Var4;
        }
        if (r7Var != null) {
            r7Var.setOnClickListener(new s(r7Var, nkVar, (byte) 12));
            zArr2 = zArr;
            r7Var.setDelegate(new ag(okVar, zArr2, j75Var, (byte) 0));
        } else {
            zArr2 = zArr;
        }
        ?? imageView = new ImageView(context2);
        final ic9 ic9Var = new ic9(2131624129, nm.M(24.0f), nm.M(24.0f), true, null);
        ic9Var.F(true);
        ic9Var.h = true;
        ic9Var.start();
        ic9Var.I(40);
        ic9Var.L(40);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(ic9Var);
        imageView.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(yle.d0(i9, 1, i3));
        frameLayout.addView(imageView, euh.d(40, 40.0f, 53, 0.0f, 8.0f, (r7Var != null ? 42 : 0) + 8, 0.0f));
        ?? linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ViewGroup viewGroup3 = viewGroup;
        viewGroup3.addView((View) linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        final yb ybVar = new yb(context2, (byte) 4);
        linearLayout.addView(c08Var, euh.l(0.5f, 0, 270));
        c08Var.setMinValue(0);
        c08Var.setMaxValue(365);
        c08Var.setWrapSelectorWheel(false);
        c08Var.setFormatter(new pb3((byte) 19));
        final c08 c08Var5 = c08Var;
        final long j5 = j3;
        a08 a08Var = new a08() {
            @Override
            public final void f(c08 c08Var6, int i11) {
                int i12;
                if (j5 == j) {
                    i12 = 1;
                } else {
                    i12 = 0;
                }
                qk.g(yb.this, null, 0L, 0L, i12, c08Var5, c08Var3, c08Var4);
            }
        };
        c08Var5.setOnValueChangedListener(a08Var);
        c08Var3.setMinValue(0);
        c08Var3.setMaxValue(23);
        linearLayout.addView(c08Var3, euh.l(0.2f, 0, 270));
        c08Var3.setFormatter(new pb3((byte) 21));
        c08Var3.setOnValueChangedListener(a08Var);
        c08Var4.setMinValue(0);
        c08Var4.setMaxValue(59);
        c08Var4.setValue(0);
        c08Var4.setFormatter(new pb3((byte) 22));
        linearLayout.addView(c08Var4, euh.l(0.3f, 0, 270));
        c08Var4.setOnValueChangedListener(a08Var);
        if (j2 <= 0 || j2 == 2147483646) {
            j4 = j5;
        } else {
            long j6 = 1000 * j2;
            j4 = j5;
            calendar2.setTimeInMillis(System.currentTimeMillis());
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            calendar2.set(11, 0);
            int timeInMillis = (int) ((j6 - calendar2.getTimeInMillis()) / 86400000);
            calendar2.setTimeInMillis(j6);
            if (timeInMillis >= 0) {
                c08Var4.setValue(calendar2.get(12));
                c08Var3.setValue(calendar2.get(11));
                c08Var5.setValue(timeInMillis);
            }
        }
        final boolean[] zArr5 = {true};
        g(ybVar, null, 0L, 0L, j4 == j ? 1 : 0, c08Var5, c08Var3, c08Var4);
        if (ConnectionsManager.getInstance(t9f.w0).isTestBackend()) {
            iArr = new int[]{0, 60, 300, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            strArr = new String[]{fj6.M0(2131748106, null), "Every minute", "Every 5 minutes", fj6.M0(2131748108, null), fj6.M0(2131748105, null), fj6.M0(2131748109, null), fj6.M0(2131748107, null), fj6.M0(2131748111, null), fj6.M0(2131748110, null), fj6.M0(2131748104, null)};
            frameLayout3 = null;
        } else {
            iArr = new int[]{0, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            frameLayout3 = null;
            strArr = new String[]{fj6.M0(2131748106, null), fj6.M0(2131748108, null), fj6.M0(2131748105, null), fj6.M0(2131748109, null), fj6.M0(2131748107, null), fj6.M0(2131748111, null), fj6.M0(2131748110, null), fj6.M0(2131748104, null)};
        }
        if (z) {
            zArr3 = zArr2;
            i4 = i10;
            iArr2 = iArr;
            f = 34.0f;
            i5 = 0;
            viewGroup2 = viewGroup3;
            f2 = 14.0f;
            calendar = calendar2;
            strArr2 = strArr;
            frameLayout4 = frameLayout3;
            r7Var2 = r7Var;
            jg7Var = frameLayout4;
        } else {
            FrameLayout frameLayout8 = new FrameLayout(context2);
            f2 = 14.0f;
            int s = yle.s(i10, yle.q1(0.075f, i8));
            int q1 = yle.q1(0.1f, i8);
            zArr3 = zArr2;
            ?? textView2 = new TextView(context2);
            textView2.setTextSize(1, 13.0f);
            textView2.setTextColor(i8);
            textView2.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
            int M = nm.M(14.0f);
            int s2 = yle.s(s, q1);
            textView2.setBackground(yle.h0(M, M, M, M, s, s2, s2));
            textView2.setGravity(17);
            strArr2 = strArr;
            f = 34.0f;
            calendar = calendar2;
            i4 = i10;
            int[] iArr4 = iArr;
            i5 = 0;
            jg7 jg7Var2 = new jg7(iArr4, iArr3, strArr2, textView2, (byte) 6);
            iArr2 = iArr4;
            jg7Var2.run();
            frameLayout8.addView((View) textView2, euh.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            viewGroup2 = viewGroup3;
            viewGroup2.addView(frameLayout8, euh.o(-1, -2));
            r7 r7Var5 = r7Var;
            jg7Var = jg7Var2;
            r7Var2 = r7Var5;
            frameLayout3 = textView2;
            frameLayout4 = frameLayout8;
        }
        r7 r7Var6 = r7Var2;
        ybVar.setPadding(nm.M(f), i5, nm.M(f), i5);
        ybVar.setGravity(17);
        ybVar.setTextColor(nkVar.g);
        ybVar.setTextSize(1, f2);
        ybVar.setTypeface(nm.o());
        int i11 = nkVar.h;
        float[] fArr = new float[1];
        fArr[i5] = 24.0f;
        ybVar.setBackground(qle.e(i11, fArr));
        viewGroup2.addView(ybVar, euh.t(-1, 48, 83, 16, 15, 16, 16));
        int i12 = i4;
        final long j7 = j4;
        final boolean[] zArr6 = zArr3;
        ybVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i13;
                zArr5[0] = false;
                if (j7 == j) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
                c08 c08Var6 = c08Var5;
                oj ojVar = c08Var3;
                pj pjVar = c08Var4;
                boolean g = qk.g(null, null, 0L, 0L, i13, c08Var6, ojVar, pjVar);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar3 = calendar;
                calendar3.setTimeInMillis(currentTimeMillis);
                calendar3.add(6, c08Var6.getValue());
                calendar3.set(11, ojVar.getValue());
                calendar3.set(12, pjVar.getValue());
                if (g) {
                    calendar3.set(13, 0);
                    calendar3.set(14, 0);
                }
                boolean z2 = zArr6[0];
                okVar.C((int) (calendar3.getTimeInMillis() / 1000), iArr3[0], z2);
                ((dz0) j75Var.b).z0.run();
            }
        });
        dz0 dz0Var2 = (dz0) j75Var.b;
        dz0Var2.Q = frameLayout5;
        dz0Var2.show();
        dz0Var2.setOnDismissListener(new nh(runnable, zArr5));
        dz0Var2.p0(i12);
        dz0Var2.E(i12);
        if (frameLayout3 != null) {
            r7Var3 = r7Var6;
            String[] strArr3 = strArr2;
            i6 = 1;
            view = imageView;
            dz0Var = dz0Var2;
            frameLayout3.setOnClickListener(new ri(frameLayout2, uleVar, dz0Var, frameLayout4, iArr2, strArr3, iArr3, (jg7) jg7Var));
        } else {
            r7Var3 = r7Var6;
            dz0Var = dz0Var2;
            i6 = 1;
            view = imageView;
        }
        final an5[] an5VarArr = new an5[i6];
        final dz0 dz0Var3 = dz0Var;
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
                ic9 ic9Var2 = ic9Var;
                int i18 = ic9Var2.e0;
                if (!z2) {
                    if (i18 >= 40) {
                        ic9Var2.I(0);
                    }
                    ic9Var2.L(40);
                    ic9Var2.start();
                } else {
                    if (i18 < 40) {
                        ic9Var2.I(40);
                    }
                    ic9Var2.L(80);
                    ic9Var2.start();
                }
                an5[] an5VarArr2 = an5VarArr;
                an5 an5Var = an5VarArr2[0];
                if (an5Var != null) {
                    an5Var.f(true);
                    an5VarArr2[0] = null;
                }
                mk7 w1 = mk7.w1(t9f.w0);
                long j8 = j;
                k2d b22 = w1.b2(Long.valueOf(j8));
                bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(-j8));
                an5 an5Var2 = new an5(context, 3);
                an5VarArr2[0] = an5Var2;
                an5Var2.t();
                an5Var2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                an5Var2.s(20.0f);
                an5Var2.u(nm.M(12.0f), nm.M(4.0f), yle.q1(0.25f, -16777216));
                if (qe2.V(O0)) {
                    if (zArr8[0]) {
                        i17 = 2131745383;
                    } else {
                        i17 = 2131745387;
                    }
                    M0 = fj6.M0(i17, null);
                } else if (O0 == null && b22 != null) {
                    if (j8 == j7) {
                        if (zArr8[0]) {
                            i15 = 2131745380;
                        } else {
                            i15 = 2131745384;
                        }
                        M0 = fj6.M0(i15, null);
                    } else {
                        if (zArr8[0]) {
                            i14 = 2131745382;
                        } else {
                            i14 = 2131745386;
                        }
                        M0 = fj6.a0(null, null, i14, faf.l(b22));
                    }
                } else {
                    if (zArr8[0]) {
                        i13 = 2131745381;
                    } else {
                        i13 = 2131745385;
                    }
                    M0 = fj6.M0(i13, null);
                }
                an5Var2.v(M0);
                an5Var2.d = 5000L;
                if (r7Var3 != null) {
                    i16 = 42;
                } else {
                    i16 = -8;
                }
                an5Var2.p(1.0f, -(i16 + 20));
                an5Var2.u0 = new ni(an5Var2, (byte) 0);
                dz0 dz0Var4 = dz0Var3;
                dz0Var4.b.setClipToPadding(false);
                dz0Var4.b.setClipChildren(false);
                dz0Var4.b.addView(an5Var2, euh.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                an5Var2.y();
            }
        });
        return j75Var;
    }

    public static j75 I(Context context, long j, ok okVar, ule uleVar) {
        return H(context, j, -1L, 0, false, okVar, null, new nk(uleVar), uleVar);
    }

    public static void J(Context context, long j, ok okVar) {
        H(context, j, -1L, 0, false, okVar, null, new nk(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, ule uleVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        if (str == null) {
            str = fj6.M0(2131689472, null);
        }
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        if (str3 == null) {
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.j(str3, new cg(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static ze M(Context context, ule uleVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = charSequence;
        alertDialog$Builder.j(str2, new cg(runnable, (byte) 4));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        return zeVar;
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
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE));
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, ule uleVar, an7 an7Var) {
        View view;
        Activity X = nm.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        ze[] zeVarArr = new ze[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i2 = yle.d5;
        ane.X(editTextBoldCursor, i2, uleVar);
        ane.D(editTextBoldCursor, yle.Gi, uleVar);
        editTextBoldCursor.setHint(str3);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setInputType(147457);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setPadding(nm.M(16.0f), nm.M(11.0f), nm.M(16.0f), nm.M(11.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(yle.k6, uleVar);
        if (str4 != null) {
            editTextBoldCursor.setText(str4);
        }
        editTextBoldCursor.setOnEditorActionListener(new sg(editTextBoldCursor, i, an7Var, zeVarArr, view, (byte) 0));
        editTextBoldCursor.addTextChangedListener(new rj(i, (pk) editTextBoldCursor));
        ShapeDrawable Z = yle.Z(nm.M(22.0f), yle.q1(0.06f, yle.u0(i2, uleVar)));
        wme K = ane.K(0.06f, i2);
        editTextBoldCursor.setBackground(Z);
        ane.j(editTextBoldCursor, Z, K, null, uleVar);
        LinearLayout j = y69.j(context, 1);
        j.addView((View) editTextBoldCursor, euh.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        zeVar.a = Math.min(nm.M(320.0f), (nm.q.x * 85) / 100);
        alertDialog$Builder.j(str5, new tg((Object) editTextBoldCursor, i, an7Var, (byte) 0));
        alertDialog$Builder.g(fj6.M0(2131752532, null), new pb3((byte) 20));
        zeVarArr[0] = zeVar;
        if (eVar != null) {
            nm.Z2(X, eVar.getClassGuid());
        }
        ze zeVar2 = zeVarArr[0];
        zeVar2.n0 = false;
        zeVar2.setOnDismissListener(new ug(editTextBoldCursor, eVar, X, (byte) 0));
        zeVarArr[0].setOnShowListener(new vg(editTextBoldCursor, (byte) 0));
        zeVarArr[0].show();
        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
    }

    public static void P(Context context, e eVar, ule uleVar, an7 an7Var) {
        O(context, eVar, fj6.M0(2131744219, null), fj6.M0(2131744226, null), fj6.M0(2131744200, null), null, 12, fj6.M0(2131751676, null), uleVar, an7Var);
    }

    public static j75 Q(Context context, long j, final ok okVar, ule uleVar, int i) {
        int i2;
        final int i3;
        kk kkVar;
        int i4;
        int v0 = yle.v0(null, yle.d5, false);
        int v02 = yle.v0(null, yle.b5, false);
        yle.v0(null, yle.sj, false);
        yle.v0(null, yle.wj, false);
        yle.v0(null, yle.y8, false);
        yle.v0(null, yle.A8, false);
        int i5 = yle.c6;
        yle.v0(null, i5, false);
        int v03 = yle.v0(null, yle.Bi, false);
        int v04 = yle.v0(null, yle.xi, false);
        yle.v0(null, yle.zi, false);
        if (context == null) {
            return null;
        }
        final j75 j75Var = new j75(context, uleVar);
        ((dz0) j75Var.b).x0 = false;
        final c08 c08Var = new c08(context, uleVar);
        c08Var.setTextColor(v0);
        c08Var.setTextOffset(nm.M(10.0f));
        c08Var.setItemCount(5);
        final ?? c08Var2 = new c08(context, uleVar);
        c08Var2.setWrapSelectorWheel(true);
        c08Var2.setAllItemsCount(24);
        c08Var2.setItemCount(5);
        c08Var2.setTextColor(v0);
        c08Var2.setTextOffset(-nm.M(10.0f));
        final ?? c08Var3 = new c08(context, uleVar);
        c08Var3.setWrapSelectorWheel(true);
        c08Var3.setAllItemsCount(60);
        c08Var3.setItemCount(5);
        c08Var3.setTextColor(v0);
        c08Var3.setTextOffset(-nm.M(34.0f));
        lj ljVar = new lj(context, c08Var, c08Var2, c08Var3, (byte) 6);
        ljVar.setOrientation(1);
        LinearLayout j2 = y69.j(context, 1);
        ljVar.addView(j2, euh.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131743789;
        } else {
            i2 = 2131746626;
        }
        textView.setText(fj6.M0(i2, null));
        textView.setTextColor(v0);
        eu2.t(textView, 1, 20.0f);
        j2.addView(textView, euh.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new q8((byte) 2));
        TextView textView2 = new TextView(context);
        ane.X(textView2, yle.t6, uleVar);
        eu2.q(14.0f, 1, 2131746625, textView2, null);
        j2.addView(textView2, euh.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new q8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ljVar.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i6 = calendar.get(1);
        ou2 ou2Var = mk7.w1(t9f.w0).r4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = ou2Var.g(timeUnit) << 1;
        final long g2 = mk7.w1(t9f.w0).r4.j.g(timeUnit) - 86400;
        final yb ybVar = new yb(context, (byte) 12);
        linearLayout.addView(c08Var, euh.l(0.5f, 0, 270));
        c08Var.setMinValue(0);
        c08Var.setMaxValue(365);
        c08Var.setWrapSelectorWheel(false);
        c08Var.setFormatter(new xf(i6, (byte) 1));
        if (i == 1) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        a08 a08Var = new a08() {
            @Override
            public final void f(c08 c08Var4, int i7) {
                qk.g(yb.this, null, g, g2, i3, c08Var, c08Var2, c08Var3);
            }
        };
        c08Var.setOnValueChangedListener(a08Var);
        c08Var2.setMinValue(0);
        c08Var2.setMaxValue(23);
        linearLayout.addView((View) c08Var2, euh.l(0.2f, 0, 270));
        c08Var2.setFormatter(new pb3((byte) 24));
        c08Var2.setOnValueChangedListener(a08Var);
        c08Var3.setMinValue(0);
        c08Var3.setMaxValue(59);
        c08Var3.setValue(0);
        c08Var3.setFormatter(new pb3((byte) 25));
        linearLayout.addView((View) c08Var3, euh.l(0.3f, 0, 270));
        c08Var3.setOnValueChangedListener(a08Var);
        if (j > 0 && j != 2147483646) {
            long j3 = 1000 * j;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            kkVar = c08Var2;
            int timeInMillis = (int) ((j3 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j3);
            if (timeInMillis >= 0) {
                c08Var3.setValue(calendar.get(12));
                kkVar.setValue(calendar.get(11));
                c08Var.setValue(timeInMillis);
            }
        } else {
            kkVar = c08Var2;
        }
        final boolean[] zArr = {true};
        final kk kkVar2 = kkVar;
        g(ybVar, null, g, g2, i3, c08Var, kkVar2, c08Var3);
        ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        ybVar.setGravity(17);
        ybVar.setTextColor(v03);
        ybVar.setTextSize(1, 14.0f);
        ybVar.setTypeface(nm.o());
        ybVar.setBackground(qle.e(v04, 8.0f));
        ljVar.addView(ybVar, euh.t(-1, 48, 83, 16, 15, 16, 4));
        final int i7 = i3;
        ybVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i7;
                c08 c08Var4 = c08Var;
                kk kkVar3 = kkVar2;
                lk lkVar = c08Var3;
                boolean g3 = qk.g(null, null, j4, j5, b, c08Var4, kkVar3, lkVar);
                long epochMilli = LocalDate.now().plusDays(c08Var4.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, kkVar3.getValue());
                calendar2.set(12, lkVar.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                okVar.C((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((dz0) j75Var.b).z0.run();
            }
        });
        u0i.b(ybVar, 0.02f, 1.2f);
        yb ybVar2 = new yb(context, (byte) 13);
        ybVar2.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        ybVar2.setGravity(17);
        if (i == 1) {
            i4 = 2131748072;
        } else {
            i4 = 2131746623;
        }
        ybVar2.setText(fj6.M0(i4, null));
        ybVar2.setTextColor(v04);
        ybVar2.setTextSize(1, 14.0f);
        int M = nm.M(8.0f);
        int i8 = yle.X5;
        int v05 = yle.v0(null, i8, false);
        int v06 = yle.v0(null, i5, false);
        qw9 h0 = yle.h0(M, M, M, M, v05, v06, v06);
        wme M2 = ane.M(i8);
        wme M3 = ane.M(i5);
        ybVar2.setBackground(h0);
        ane.j(ybVar2, h0, M2, M3, null);
        ljVar.addView(ybVar2, euh.t(-1, 48, 83, 16, 0, 16, 16));
        ybVar2.setOnClickListener(new b0(zArr, okVar, j75Var, (byte) 3));
        u0i.b(ybVar2, 0.02f, 1.2f);
        dz0 dz0Var = (dz0) j75Var.b;
        dz0Var.Q = ljVar;
        dz0Var.show();
        dz0Var.setOnDismissListener(new h5(zArr));
        dz0Var.p0(v02);
        dz0Var.E(v02);
        return j75Var;
    }

    public static ze R(e eVar, ule uleVar) {
        URLSpan[] uRLSpanArr;
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        od6 od6Var = new od6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(fj6.M0(2131753938, null).replace("\n", "<br>")));
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new jj(uRLSpan.getURL(), eVar, (byte) 1), spanStart, spanEnd, 0);
        }
        od6Var.setText(spannableString);
        od6Var.setTextSize(1, 16.0f);
        ane.G(od6Var, yle.e5, uleVar);
        ane.C(od6Var, yle.f5, uleVar);
        od6Var.setPadding(nm.M(23.0f), 0, nm.M(23.0f), 0);
        od6Var.setMovementMethod(new jm((byte) 0));
        ane.X(od6Var, yle.d5, uleVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, eVar.getParentActivity());
        alertDialog$Builder.n(od6Var);
        String M0 = fj6.M0(2131753939, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.j(fj6.M0(2131753937, null), new h6(eVar, (byte) 2));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        return zeVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, ule uleVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        alertDialog$Builder.a.V = fj6.M0(2131748193, null);
        c08 c08Var = new c08(context, null);
        c08Var.setMinValue(0);
        c08Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            c08Var.setValue(i);
        } else if (i == 30) {
            c08Var.setValue(16);
        } else if (i == 60) {
            c08Var.setValue(17);
        } else if (i == 3600) {
            c08Var.setValue(18);
        } else if (i == 86400) {
            c08Var.setValue(19);
        } else if (i == 604800) {
            c08Var.setValue(20);
        } else if (i == 0) {
            c08Var.setValue(0);
        }
        c08Var.setFormatter(new sh((byte) 10));
        alertDialog$Builder.n(c08Var);
        alertDialog$Builder.g(fj6.M0(2131751277, null), new n(encryptedChat, c08Var, (byte) 6));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, xle xleVar, wle wleVar) {
        wle wleVar2;
        int i2;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        String str2 = null;
        editTextBoldCursor.setBackground(null);
        ane.F(editTextBoldCursor, yle.o5, yle.p5, yle.k7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.V = fj6.M0(2131747859, null);
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.j(fj6.M0(2131751676, null), new xha((byte) 7));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(nm.X2(fj6.M0(2131751037, null)));
        } else {
            textView.setText(fj6.M0(2131751038, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(nm.M(23.0f), nm.M(12.0f), nm.M(23.0f), nm.M(6.0f));
        int i3 = yle.d5;
        ane.X(textView, i3, null);
        linearLayout.addView(textView, euh.o(-1, -2));
        editTextBoldCursor.setTextSize(1, 16.0f);
        ane.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.B(yle.A6, null);
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, nm.M(4.0f), 0, 0);
        linearLayout.addView((View) editTextBoldCursor, euh.t(-1, 36, 51, 24, 6, 24, 0));
        editTextBoldCursor.setOnEditorActionListener(new xi((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        h50.s(9306112, hashMap, "Berry", 14598550, "Brandy");
        h50.s(8391495, hashMap, "Cherry", 16744272, "Coral");
        h50.s(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        h50.s(14725375, hashMap, "Mauve", 16761035, "Pink");
        h50.s(16711680, hashMap, "Red", 16711807, "Rose");
        h50.s(8406555, hashMap, "Russet", 16720896, "Scarlet");
        h50.s(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        h50.s(16760576, hashMap, "Amber", 15438707, "Apricot");
        h50.s(16508850, hashMap, "Banana", 10601738, "Citrus");
        h50.s(11560192, hashMap, "Ginger", 16766720, "Gold");
        h50.s(16640272, hashMap, "Lemon", 16753920, "Orange");
        h50.s(16770484, hashMap, "Peach", 16739155, "Persimmon");
        h50.s(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        h50.s(16763004, hashMap, "Topaz", 16776960, "Yellow");
        h50.s(3688720, hashMap, "Clover", 8628829, "Cucumber");
        h50.s(5294200, hashMap, "Emerald", 11907932, "Olive");
        h50.s(65280, hashMap, "Green", 43115, "Jade");
        h50.s(2730887, hashMap, "Jungle", 12582656, "Lime");
        h50.s(776785, hashMap, "Malachite", 10026904, "Mint");
        h50.s(11394989, hashMap, "Moss", 3234721, "Azure");
        h50.s(255, hashMap, "Blue", 18347, "Cobalt");
        h50.s(5204422, hashMap, "Indigo", 96647, "Lagoon");
        h50.s(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        h50.s(128, hashMap, "Navy", 3101086, "Sapphire");
        h50.s(7788522, hashMap, "Sky", 32896, "Teal");
        h50.s(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        h50.s(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        h50.s(13148872, hashMap, "Lilac", 11894492, "Lavender");
        h50.s(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        h50.s(6684825, hashMap, "Purple", 14204888, "Thistle");
        h50.s(14315734, hashMap, "Orchid", 2361920, "Violet");
        h50.s(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        h50.s(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        h50.s(7365973, hashMap, "Coffee", 7956873, "Rum");
        h50.s(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        h50.s(12759680, hashMap, "Sand", 8924439, "Sienna");
        h50.s(7864585, hashMap, "Maple", 15787660, "Khaki");
        h50.s(12088115, hashMap, "Copper", 12144200, "Chestnut");
        h50.s(15653316, hashMap, "Almond", 16776656, "Cream");
        h50.s(12186367, hashMap, "Diamond", 11109127, "Honey");
        h50.s(16777200, hashMap, "Ivory", 15392968, "Pearl");
        h50.s(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        h50.s(16777215, hashMap, "White", 8421504, "Gray");
        h50.s(0, hashMap, "Black", 15266260, "Chrome");
        h50.s(3556687, hashMap, "Charcoal", 789277, "Ebony");
        h50.s(12632256, hashMap, "Silver", 16119285, "Smoke");
        h50.s(2499381, hashMap, "Steel", 5220413, "Apple");
        h50.s(8434628, hashMap, "Glacier", 16693933, "Melon");
        h50.s(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        if (wleVar == null) {
            wleVar2 = yle.B0().i(false);
        } else {
            wleVar2 = wleVar;
        }
        if (wleVar2 == null || (i2 = wleVar2.c) == 0) {
            i2 = nm.q(yle.q0())[0];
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
            str = zt6.q((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        editTextBoldCursor.setText(str);
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        vg vgVar = new vg(editTextBoldCursor, (byte) 2);
        ze zeVar = alertDialog$Builder.a;
        zeVar.setOnShowListener(vgVar);
        eVar.showDialog(zeVar);
        editTextBoldCursor.requestFocus();
        zeVar.d(-1).setOnClickListener(new yi(eVar, editTextBoldCursor, wleVar, xleVar, zeVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, ubf ubfVar) {
        if (activity == null) {
            return;
        }
        int v0 = yle.v0(null, yle.d5, false);
        int v02 = yle.v0(null, yle.b5, false);
        yle.v0(null, yle.sj, false);
        yle.v0(null, yle.wj, false);
        yle.v0(null, yle.y8, false);
        yle.v0(null, yle.A8, false);
        yle.v0(null, yle.c6, false);
        yle.v0(null, yle.Bi, false);
        yle.v0(null, yle.xi, false);
        yle.v0(null, yle.zi, false);
        dz0 j = nu8.j(activity, false, 1, null);
        j.x0 = false;
        ?? c08Var = new c08(activity, null);
        lj ljVar = new lj(activity, c08Var);
        ljVar.setOrientation(0);
        ljVar.setWeightSum(1.0f);
        c08Var.setAllItemsCount(24);
        c08Var.setItemCount(5);
        c08Var.setTextColor(v0);
        c08Var.setGravity(5);
        c08Var.setTextOffset(-nm.M(12.0f));
        ?? c08Var2 = new c08(activity, null);
        c08Var2.setWrapSelectorWheel(true);
        c08Var2.setAllItemsCount(60);
        c08Var2.setItemCount(5);
        c08Var2.setTextColor(v0);
        c08Var2.setGravity(3);
        c08Var2.setTextOffset(nm.M(12.0f));
        final zh zhVar = new zh(i2, i3, (kj) c08Var, (mj) c08Var2, i, ljVar);
        ljVar.addView((View) c08Var, euh.l(0.5f, 0, 270));
        c08Var.setFormatter(new sh((byte) 8));
        c08Var.setOnValueChangedListener(new a08() {
            @Override
            public final void f(c08 c08Var3, int i4) {
                byte b = r2;
                zh zhVar2 = zhVar;
                switch (b) {
                    case 0:
                        zhVar2.a(Boolean.TRUE);
                        return;
                    default:
                        zhVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        ljVar.addView((View) c08Var2, euh.l(0.5f, 0, 270));
        c08Var2.setFormatter(new sh((byte) 9));
        c08Var2.setOnValueChangedListener(new a08() {
            @Override
            public final void f(c08 c08Var3, int i4) {
                byte b = r2;
                zh zhVar2 = zhVar;
                switch (b) {
                    case 0:
                        zhVar2.a(Boolean.TRUE);
                        return;
                    default:
                        zhVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        zhVar.a(Boolean.FALSE);
        nj njVar = new nj(activity, c08Var, c08Var2);
        njVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        frameLayout.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new q8((byte) 8));
        njVar.addView(frameLayout, euh.t(-1, -2, 51, 22, 0, 0, 4));
        njVar.addView(ljVar, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        w61 w61Var = new w61(null, activity, true);
        w61Var.setRoundRadius(24);
        w61Var.i(fj6.M0(2131745195, null), false, true);
        w61Var.setOnClickListener(new g5(r1, (byte) 1));
        njVar.addView(w61Var, euh.t(-1, 48, 0, 16, 12, 16, 12));
        j.Q = njVar;
        j.show();
        j.setOnDismissListener(new ug(ubfVar, c08Var, c08Var2, (byte) 1));
        j.p0(v02);
        j.E(v02);
        dz0[] dz0VarArr = {j};
    }

    public static ze V(Activity activity, final long j, final long j2, String str, final Runnable runnable, ule uleVar) {
        String[] strArr;
        boolean z;
        final String str2 = str;
        SharedPreferences sharedPreferences = mk7.w1(t9f.w0).c4;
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
            strArr = new String[]{fj6.M0(2131743028, null), fj6.M0(2131744889, null), fj6.M0(2131748329, null), fj6.M0(2131743027, null)};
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
            strArr = new String[]{fj6.M0(2131743027, null), fj6.M0(2131743028, null), fj6.M0(2131744889, null), fj6.M0(2131748329, null), fj6.M0(2131747353, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout m = sh4.m(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            qc9 qc9Var = new qc9(activity, uleVar);
            qc9Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            qc9Var.setTag(Integer.valueOf(i3));
            a(qc9Var, yle.a7, yle.y5, uleVar);
            String str3 = strArr2[i3];
            if (iArr[0] == i3) {
                z = z2;
            } else {
                z = false;
            }
            qc9Var.b(str3, z);
            m.addView(qc9Var);
            qc9Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = mk7.w1(t9f.w0).c4.edit();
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
                        dz7.n(t9f.w0).f(j3, j2);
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
                            dz7.n(t9f.w0).g(2);
                        } else if (str4.equals("vibrate_group")) {
                            dz7.n(t9f.w0).g(0);
                        } else {
                            boolean equals = str4.equals("vibrate_react");
                            int i7 = t9f.w0;
                            if (equals) {
                                dz7.n(i7).g(4);
                            } else {
                                dz7.n(i7).g(1);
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
        String M0 = fj6.M0(2131743029, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(fj6.M0(2131752532, null), null);
        return zeVar;
    }

    public static ze W(Context context, ule uleVar, String[] strArr, int i, String str, String str2, pv2 pv2Var) {
        ule uleVar2;
        boolean z;
        int i2;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    uleVar2 = uleVar;
                    z = true;
                    break;
                }
            }
        }
        uleVar2 = uleVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, context);
        int i3 = yle.F5;
        alertDialog$Builder.l(i, 72, yle.v0(null, i3, false), null);
        alertDialog$Builder.m(i3, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder X2 = nm.X2(str);
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = X2;
        if (z) {
            i2 = 2131746832;
        } else {
            i2 = 2131752852;
        }
        alertDialog$Builder.j(fj6.M0(i2, null), new rh(z, context, atomicBoolean, pv2Var, (byte) 0));
        alertDialog$Builder.g(fj6.M0(2131752847, null), new n(atomicBoolean, pv2Var, (byte) 3));
        zeVar.setOnDismissListener(new yg(atomicBoolean, pv2Var, (byte) 1));
        return zeVar;
    }

    public static void X(int i, long j, int i2, ubf ubfVar) {
        Y(i, j, i2, ubfVar, 0L);
    }

    public static boolean Y(final int r24, final long r25, int r27, defpackage.ubf r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk.Y(int, long, int, ubf, long):boolean");
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, ubf ubfVar) {
        ule y73Var;
        ule uleVar;
        if (arrayList.isEmpty()) {
            ubfVar.a(new HashMap());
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
            long Q1 = mk7.w1(i).Q1(longValue);
            if (Q1 <= j && longValue > j) {
                Q1 = gj3.j(mk7.w1(i).R2(longValue));
            }
            hashMap.put(l, Long.valueOf(Q1));
            j2 += Q1;
            long j3 = j;
            h7b.v(i, false).P.put(l, Integer.valueOf(i2));
            int i6 = (Q1 > j3 ? 1 : (Q1 == j3 ? 0 : -1));
            if (i6 > 0) {
                i5++;
            }
            if (i6 > 0 && z && mk7.w1(i).d4.getLong(nu8.n(longValue, "ask_paid_message_", "_price"), j3) < Q1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i7 = i3;
        long max = j2 * Math.max(1, i2);
        if (!z && max > 0) {
            Activity v0 = nm.v0();
            e T = LaunchActivity.T();
            if (!PhotoViewer.s0().W0()) {
                if (T != null) {
                    if (!T.hasShownSheet()) {
                        y73Var = T.getResourceProvider();
                        uleVar = y73Var;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) nm.X2(fj6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) nm.X2(fj6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', fj6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                        f0(v0, fj6.M0(2131748160, null), spannableStringBuilder, fj6.M0(2131748173, null), fj6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new uf(i, max, uleVar, ubfVar, v0, arrayList, hashMap), uleVar, true);
                        return true;
                    }
                } else {
                    uleVar = null;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) nm.X2(fj6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.append((CharSequence) nm.X2(fj6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', fj6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                    f0(v0, fj6.M0(2131748160, null), spannableStringBuilder2, fj6.M0(2131748173, null), fj6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new uf(i, max, uleVar, ubfVar, v0, arrayList, hashMap), uleVar, true);
                    return true;
                }
            }
            y73Var = new y73();
            uleVar = y73Var;
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
            spannableStringBuilder22.append((CharSequence) nm.X2(fj6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
            spannableStringBuilder22.append((CharSequence) " ");
            spannableStringBuilder22.append((CharSequence) nm.X2(fj6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', fj6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
            f0(v0, fj6.M0(2131748160, null), spannableStringBuilder22, fj6.M0(2131748173, null), fj6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new uf(i, max, uleVar, ubfVar, v0, arrayList, hashMap), uleVar, true);
            return true;
        }
        ubfVar.a(hashMap);
        return false;
    }

    public static void a(qc9 qc9Var, int i, int i2, ule uleVar) {
        for (int i3 = 0; i3 < qc9Var.getChildCount(); i3++) {
            View childAt = qc9Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                ane.O((RadioButton) childAt, i, i2, uleVar);
                return;
            }
        }
        qc9Var.a(yle.u0(i, uleVar), yle.u0(i2, uleVar));
    }

    public static boolean a0(int i, long j) {
        long Q1 = mk7.w1(i).Q1(j);
        if (Q1 <= 0 && j > 0) {
            Q1 = gj3.j(mk7.w1(i).R2(j));
        }
        if (Q1 > 0 && Q1 > mk7.w1(i).d4.getLong(nu8.n(j, "ask_paid_message_", "_price"), 0L)) {
            return true;
        }
        return false;
    }

    public static void b(c08 c08Var, c08 c08Var2, c08 c08Var3) {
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
        c08Var3.setMaxValue(i7);
        c08Var3.setMinValue(i4);
        int value = c08Var3.getValue();
        if (value == i7) {
            i = i8;
        } else {
            i = 11;
        }
        c08Var2.setMaxValue(i);
        if (value == i4) {
            i2 = i5;
        } else {
            i2 = 0;
        }
        c08Var2.setMinValue(i2);
        int value2 = c08Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i7 && value2 == i8) {
            actualMaximum = Math.min(i9, actualMaximum);
        }
        c08Var.setMaxValue(actualMaximum);
        if (value == i4 && value2 == i5) {
            i3 = i6;
        }
        c08Var.setMinValue(i3);
    }

    public static void b0(pk pkVar, ze zeVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            nm.x1(pkVar);
            String obj = pkVar.getText().toString();
            int i = yle.a;
            xle xleVar = new xle();
            File h = a.h();
            xleVar.b = new File(h, "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            xleVar.a = obj;
            yle.e0 = yle.b1(yle.I.m0);
            xleVar.I = t9f.w0;
            yle.w1(xleVar, true, true, false);
            ex7.e().k(ex7.x4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), xleVar);
            zeVar.dismiss();
            SharedPreferences g1 = mk7.g1();
            if (g1.getBoolean("themehint", false)) {
                return;
            }
            g1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), fj6.M0(2131751633, null), 1).show();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public static long c(w61 w61Var, c08 c08Var, c08 c08Var2, c08 c08Var3, c08 c08Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((c08Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (c08Var2.getValue() - 120) % 12);
        c08Var.setMinValue(1);
        c08Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = c08Var.getValue();
        int value3 = c08Var3.getValue();
        int value4 = c08Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (w61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            w61Var.setText(fj6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    public static android.app.Dialog c0(final int r23, org.telegram.tgnet.TLRPC.TL_error r24, org.telegram.ui.ActionBar.e r25, org.telegram.tgnet.TLObject r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):android.app.Dialog");
    }

    public static void d(c08 c08Var, c08 c08Var2, c08 c08Var3) {
        int i;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 1;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        c08Var3.setMinValue(i3);
        int value = c08Var3.getValue();
        if (value == i3) {
            i = i4;
        } else {
            i = 0;
        }
        c08Var2.setMinValue(i);
        int value2 = c08Var2.getValue();
        if (value == i3 && value2 == i4) {
            i2 = i5;
        }
        c08Var.setMinValue(i2);
    }

    public static void d0(Context context, ule uleVar, String str, d5d d5dVar, final ubf ubfVar, s72 s72Var) {
        final View view;
        Activity X = nm.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        final ze[] zeVarArr = new ze[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        String M0 = fj6.M0(2131746684, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131746685, null);
        final ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = yle.d5;
        ane.X(editTextBoldCursor, i, uleVar);
        ane.D(editTextBoldCursor, yle.Gi, uleVar);
        editTextBoldCursor.setHint(fj6.M0(2131746683, null));
        editTextBoldCursor.setInputType(17);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setSingleLine(false);
        editTextBoldCursor.setPadding(nm.M(16.0f), nm.M(13.0f), nm.M(16.0f), nm.M(13.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(yle.k6, uleVar);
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
                xj xjVar = xj.this;
                String trim = xjVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    matches = false;
                } else {
                    matches = qk.a.matcher(trim.trim()).matches();
                }
                if (!matches) {
                    nm.E3(xjVar);
                    return true;
                }
                ubfVar.a(trim);
                ze zeVar2 = zeVarArr[0];
                if (zeVar2 != null) {
                    zeVar2.dismiss();
                }
                View view2 = view;
                if (view2 != null) {
                    view2.requestFocus();
                }
                return true;
            }
        });
        ShapeDrawable Z = yle.Z(nm.M(22.0f), yle.q1(0.06f, yle.u0(i, uleVar)));
        wme K = ane.K(0.06f, i);
        editTextBoldCursor.setBackground(Z);
        ane.j(editTextBoldCursor, Z, K, null, uleVar);
        LinearLayout j = y69.j(context, 1);
        j.addView((View) editTextBoldCursor, euh.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
        int i2 = mzf.f;
        if (d5dVar != null && (d5dVar.site_name != null || d5dVar.title != null || d5dVar.description != null || d5dVar.photo != null || d5dVar.document != null)) {
            mzf mzfVar = new mzf(context, uleVar);
            mzfVar.setWebPage(d5dVar);
            j.addView(mzfVar, euh.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
        }
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        zeVar.a = Math.min(nm.M(320.0f), (nm.q.x * 85) / 100);
        alertDialog$Builder.j(fj6.M0(2131751277, null), new n(editTextBoldCursor, ubfVar, (byte) 5));
        alertDialog$Builder.g(fj6.M0(2131752532, null), new sh((byte) 11));
        if (s72Var != null) {
            alertDialog$Builder.h(fj6.M0(2131751521, null), new l0(s72Var, (byte) 16));
        }
        zeVarArr[0] = zeVar;
        zeVar.n0 = false;
        zeVar.setOnDismissListener(new n1(editTextBoldCursor, (byte) 2));
        zeVarArr[0].setOnShowListener(new ci(editTextBoldCursor, (byte) 0));
        zeVarArr[0].show();
        TextView textView = (TextView) zeVarArr[0].d(-3);
        if (textView != null) {
            ane.X(textView, yle.k7, null);
        }
    }

    public static void e(TextView textView, c08 c08Var, vj vjVar, wj wjVar) {
        String str;
        String str2;
        int value = c08Var.getValue();
        int value2 = vjVar.getValue();
        int value3 = wjVar.getValue();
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
            str = fj6.G(i, "Days", new Object[0]);
        }
        if (i2 <= 0) {
            str2 = "";
        } else {
            str2 = fj6.G(i2, "Hours", new Object[0]);
        }
        if (i3 > 0) {
            str3 = fj6.G(i3, "Minutes", new Object[0]);
        }
        textView.setText(fj6.a0(null, null, 2131746705, fj6.a0(null, null, 2131746704, str, str2, str3).trim()));
    }

    public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
        if (tL_error != null && tL_error.code != 406 && tL_error.text != null && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = fj6.M0(2131689472, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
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
                    zeVar.X = fj6.M0(2131748364, null);
                    break;
                case 1:
                    zeVar.X = fj6.M0(2131746123, null);
                    break;
                case 2:
                    zeVar.X = fj6.M0(2131751671, null);
                    break;
                case 3:
                case '\b':
                case '\r':
                    if (z) {
                        zeVar.X = fj6.M0(2131752195, null);
                        break;
                    } else {
                        zeVar.X = fj6.M0(2131749031, null);
                        break;
                    }
                case 4:
                    zeVar.X = fj6.M0(2131743143, null);
                    break;
                case 5:
                    zeVar.X = fj6.M0(2131747662, null);
                    alertDialog$Builder.g(fj6.M0(2131747932, null), new h6(eVar, (byte) 1));
                    break;
                case 6:
                    if (z) {
                        zeVar.X = fj6.M0(2131752193, null);
                        break;
                    } else {
                        zeVar.X = fj6.M0(2131749029, null);
                        break;
                    }
                case 7:
                case 11:
                    if (tLObject instanceof wtd) {
                        zeVar.X = fj6.M0(2131754357, null);
                        break;
                    } else {
                        zeVar.X = fj6.M0(2131754470, null);
                        break;
                    }
                case '\t':
                    zeVar.X = fj6.M0(2131742153, null);
                    break;
                case '\n':
                    zeVar.X = fj6.M0(2131754458, null);
                    break;
                case '\f':
                    if (z) {
                        zeVar.X = fj6.M0(2131752196, null);
                        break;
                    } else {
                        zeVar.X = fj6.M0(2131749032, null);
                        break;
                    }
                case 14:
                    if (z) {
                        zeVar.X = fj6.M0(2131752194, null);
                        break;
                    } else {
                        zeVar.X = fj6.M0(2131749030, null);
                        break;
                    }
                case 15:
                    zeVar.V = fj6.M0(2131752207, null);
                    if (tLObject instanceof ysd) {
                        zeVar.X = fj6.M0(2131752209, null);
                        break;
                    } else {
                        zeVar.X = fj6.M0(2131752208, null);
                        break;
                    }
                case 16:
                    zeVar.V = fj6.M0(2131752207, null);
                    zeVar.X = fj6.M0(2131743172, null);
                    break;
                case 17:
                    if (z) {
                        zeVar.X = fj6.M0(2131752192, null);
                        break;
                    } else {
                        zeVar.X = fj6.M0(2131749028, null);
                        break;
                    }
                case 18:
                    zeVar.X = fj6.M0(2131754469, null);
                    break;
                case 19:
                    if (z2) {
                        zeVar.X = fj6.M0(2131748753, null);
                        break;
                    } else if (z) {
                        zeVar.X = fj6.M0(2131748754, null);
                        break;
                    } else {
                        zeVar.X = fj6.M0(2131748751, null);
                        break;
                    }
                case 20:
                    zeVar.V = fj6.M0(2131742716, null);
                    zeVar.X = fj6.M0(2131742786, null);
                    break;
                default:
                    zeVar.X = fj6.M0(2131751028, null) + "\n" + tL_error.text;
                    break;
            }
            h50.v(null, 2131747363, alertDialog$Builder, null);
        }
    }

    public static void f(int i, bxb bxbVar, efd efdVar) {
        k2d k2dVar;
        if (efdVar != null && !efdVar.missing_invitees.isEmpty() && bxbVar != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList<ejc> arrayList4 = efdVar.missing_invitees;
            int size = arrayList4.size();
            int i2 = 0;
            while (i2 < size) {
                ejc ejcVar = arrayList4.get(i2);
                i2++;
                ejc ejcVar2 = ejcVar;
                if (efdVar.updates != null) {
                    for (int i3 = 0; i3 < efdVar.updates.users.size(); i3++) {
                        k2dVar = efdVar.updates.users.get(i3);
                        if (k2dVar.id == ejcVar2.user_id) {
                            break;
                        }
                    }
                }
                k2dVar = null;
                if (k2dVar == null) {
                    k2dVar = mk7.w1(i).b2(Long.valueOf(ejcVar2.user_id));
                }
                if (k2dVar != null) {
                    arrayList.add(k2dVar);
                    if (ejcVar2.premium_required_for_pm) {
                        arrayList2.add(Long.valueOf(k2dVar.id));
                    }
                    if (ejcVar2.premium_would_allow_invite) {
                        arrayList3.add(Long.valueOf(k2dVar.id));
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                nm.i3(new xe7(i, bxbVar, arrayList, arrayList2, arrayList3, (byte) 2), 200L);
            }
        }
    }

    public static ze f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, ubf ubfVar, ule uleVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        if (activity == null) {
            ubfVar.a(Boolean.FALSE);
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, activity);
        oi2[] oi2VarArr = new oi2[1];
        boolean[] zArr = {false};
        yb ybVar = new yb(activity, (byte) 14);
        ex7.i(ybVar);
        ane.X(ybVar, yle.d5, uleVar);
        ybVar.setTextSize(1, 16.0f);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ybVar.setGravity(i | 48);
        ybVar.setText(charSequence);
        fj fjVar = new fj(activity, oi2VarArr, (byte) 4);
        ze zeVar = alertDialog$Builder.a;
        zeVar.K = (byte) 6;
        alertDialog$Builder.n(fjVar);
        TextView textView = new TextView(activity);
        sh4.w(textView, yle.y8, uleVar, 1, 20.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (fj6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        fjVar.addView(textView, euh.d(-1, -2.0f, i3 | 48, 24.0f, 8.0f, 24.0f, 0.0f));
        if (fj6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        fjVar.addView(ybVar, euh.d(-2, -2.0f, i4 | 48, 24.0f, 48.0f, 24.0f, 6.0f));
        if (!TextUtils.isEmpty(charSequence2)) {
            oi2 oi2Var = new oi2(1, uleVar, activity);
            oi2VarArr[0] = oi2Var;
            int i7 = yle.c6;
            qw9 d0 = yle.d0(yle.u0(i7, uleVar), 7, nm.M(12.0f));
            wme M2 = ane.M(i7);
            oi2Var.setBackground(d0);
            ane.j(oi2Var, d0, null, M2, uleVar);
            oi2VarArr[0].setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) oi2VarArr[0].getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (fj6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            layoutParams.gravity = i5 | 16;
            oi2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
            oi2VarArr[0].e(charSequence2, "", false, false, false);
            oi2 oi2Var2 = oi2VarArr[0];
            if (fj6.a0) {
                i6 = nm.M(4.0f);
            } else {
                i6 = 0;
            }
            int M3 = nm.M(12.0f);
            if (fj6.a0) {
                M = 0;
            } else {
                M = nm.M(4.0f);
            }
            oi2Var2.setPadding(i6, M3, M, nm.M(12.0f));
            fjVar.addView(oi2VarArr[0], euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
            oi2VarArr[0].setOnClickListener(new kf(zArr, (byte) 5));
        }
        alertDialog$Builder.j(str2, new ej((byte) 0, ubfVar, zArr));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        if (z) {
            zeVar.Y0 = true;
        }
        zeVar.show();
        return zeVar;
    }

    public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, c08 c08Var, c08 c08Var2, c08 c08Var3) {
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
        int value = c08Var.getValue();
        int value2 = c08Var2.getValue();
        int value3 = c08Var3.getValue();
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
        c08Var.setMinValue(0);
        int i15 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i15 > 0) {
            c08Var.setMaxValue(i3);
        }
        int value4 = c08Var.getValue();
        if (value4 == 0) {
            i6 = i13;
        } else {
            i6 = 0;
        }
        c08Var2.setMinValue(i6);
        if (i15 > 0) {
            if (value4 == i3) {
                i10 = i4;
            } else {
                i10 = 23;
            }
            c08Var2.setMaxValue(i10);
        }
        int value5 = c08Var2.getValue();
        if (value4 == 0 && value5 == i13) {
            i7 = i14;
        } else {
            i7 = 0;
        }
        c08Var3.setMinValue(i7);
        if (i15 > 0) {
            if (value4 == i3 && value5 == i4) {
                i9 = i12;
            } else {
                i9 = 59;
            }
            c08Var3.setMaxValue(i9);
        }
        int value6 = c08Var3.getValue();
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
            textView.setText(fj6.D0().w0((i * 3) + i8).format(timeInMillis2));
        }
        if (textView2 != null) {
            int i17 = (int) ((timeInMillis2 - j3) / 1000);
            if (i17 > 86400) {
                z2 = false;
                G = fj6.G(Math.round(i17 / 86400.0f), "DaysSchedule", new Object[0]);
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (i17 >= 3600) {
                    G = fj6.G(Math.round(i17 / 3600.0f), "HoursSchedule", new Object[0]);
                } else if (i17 >= 60) {
                    G = fj6.G(Math.round(i17 / 60.0f), "MinutesSchedule", new Object[0]);
                } else {
                    G = fj6.G(i17, "SecondsSchedule", new Object[0]);
                }
            }
            if (textView2.getTag() != null) {
                z = true;
                Object[] objArr = new Object[1];
                objArr[z2 ? 1 : 0] = G;
                textView2.setText(fj6.a0("VoipChannelScheduleInfo", null, 2131742873, objArr));
            } else {
                z = true;
                Object[] objArr2 = new Object[1];
                objArr2[z2 ? 1 : 0] = G;
                textView2.setText(fj6.a0("VoipGroupScheduleInfo", null, 2131742752, objArr2));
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

    public static void g0(org.telegram.ui.ActionBar.e r29, long r30, final defpackage.k2d r32, final defpackage.bxb r33, final org.telegram.tgnet.TLRPC.EncryptedChat r34, final boolean r35, defpackage.dxb r36, final defpackage.vm7 r37, defpackage.ule r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk.g0(org.telegram.ui.ActionBar.e, long, k2d, bxb, org.telegram.tgnet.TLRPC$EncryptedChat, boolean, dxb, vm7, ule):void");
    }

    public static boolean h(Context context, int i, long j, boolean z) {
        bxb O0;
        if (gj3.y(j) && (O0 = mk7.w1(i).O0(Long.valueOf(-j))) != null && O0.slowmode_enabled && !qe2.N(O0)) {
            if (!z) {
                dxb P0 = mk7.w1(i).P0(O0.id);
                if (P0 == null) {
                    P0 = cn7.c0(i).J0(O0.id, qe2.T(O0), new CountDownLatch(1), false, false, 0);
                }
                if (P0 != null && P0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                    z = true;
                }
            }
            if (z) {
                K(context, O0.title, fj6.M0(2131744796, null)).o();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void h0(yv1 yv1Var, dc7 dc7Var, long j, ule uleVar, hn1 hn1Var) {
        k2d k2dVar;
        bxb bxbVar;
        int M;
        int M2;
        if (yv1Var.getParentActivity() != null && dc7Var != null) {
            j5 accountInstance = yv1Var.getAccountInstance();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                k2dVar = mk7.w1(accountInstance.a).b2(Long.valueOf(j));
            } else {
                k2dVar = null;
            }
            if (i < 0) {
                bxbVar = mk7.w1(accountInstance.a).O0(Long.valueOf(-j));
            } else {
                bxbVar = null;
            }
            if (k2dVar != null || bxbVar != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, yv1Var.getParentActivity());
                ze zeVar = alertDialog$Builder.a;
                zeVar.Q0 = false;
                zeVar.R = new n1(hn1Var, (byte) 3);
                zeVar.V = fj6.M0(2131753646, null);
                if (k2dVar != null) {
                    zeVar.X = nm.X2(fj6.a0("BlockUserReplyAlert", null, 2131753640, faf.k(k2dVar, true)));
                } else {
                    zeVar.X = nm.X2(fj6.a0("BlockUserReplyAlert", null, 2131753640, bxbVar.title));
                }
                LinearLayout linearLayout = new LinearLayout(yv1Var.getParentActivity());
                linearLayout.setOrientation(1);
                oi2[] oi2VarArr = {new oi2(1, uleVar, yv1Var.getParentActivity())};
                oi2VarArr[0].setBackgroundDrawable(yle.L0(false));
                oi2VarArr[0].setTag(0);
                oi2VarArr[0].e(fj6.M0(2131751425, null), "", true, false, false);
                oi2 oi2Var = oi2VarArr[0];
                if (fj6.a0) {
                    M = nm.M(16.0f);
                } else {
                    M = nm.M(8.0f);
                }
                if (fj6.a0) {
                    M2 = nm.M(8.0f);
                } else {
                    M2 = nm.M(16.0f);
                }
                oi2Var.setPadding(M, 0, M2, 0);
                linearLayout.addView(oi2VarArr[0], euh.o(-1, -2));
                oi2VarArr[0].setOnClickListener(new si(oi2VarArr, (byte) 1));
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(fj6.M0(2131753649, null), new ui(k2dVar, accountInstance, yv1Var, bxbVar, dc7Var, oi2VarArr, uleVar));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                yv1Var.showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, null);
                }
            }
        }
    }

    public static ze i(Activity activity, mk mkVar) {
        if (t9f.c() < 2) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        ze zeVar = alertDialog$Builder.a;
        ce ceVar = zeVar.M0;
        ze[] zeVarArr = new ze[1];
        LinearLayout m = sh4.m(activity, 1);
        for (int i = 0; i < 4; i++) {
            if (t9f.h(i).f() != null) {
                k5 k5Var = new k5(activity, false);
                k5Var.f = i;
                k2d f = t9f.h(i).f();
                sd0 sd0Var = k5Var.e;
                sd0Var.p(f);
                k5Var.a.l(jx2.m(0, f.first_name, f.last_name), false);
                cg0 cg0Var = k5Var.c;
                cg0Var.getImageReceiver().d = i;
                cg0Var.g(f, sd0Var);
                k5Var.d.setVisibility(4);
                k5Var.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
                k5Var.setBackgroundDrawable(yle.L0(false));
                m.addView(k5Var, euh.o(-1, 50));
                k5Var.setOnClickListener(new b0(zeVarArr, ceVar, mkVar, (byte) 4));
            }
        }
        zeVar.V = fj6.M0(2131745194, null);
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(fj6.M0(2131752532, null), null);
        zeVarArr[0] = zeVar;
        return zeVar;
    }

    public static void i0(Context context, int i, long j) {
        dz0 h = y69.h(1, null, context, false);
        LinearLayout j2 = y69.j(context, 1);
        j2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, euh.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232805);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, euh.e(-1, -1, 17));
        int M = nm.M(80.0f);
        int i2 = yle.xi;
        ShapeDrawable I = yle.I(M, yle.v0(null, i2, false));
        wme M2 = ane.M(i2);
        frameLayout2.setBackground(I);
        ane.j(frameLayout2, I, M2, null, null);
        frameLayout.addView(frameLayout2, euh.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        int i3 = yle.A6;
        sh4.w(textView, i3, null, 1, 20.0f);
        textView.setText(fj6.M0(2131752567, null));
        textView.setGravity(17);
        TextView l = y69.l(j2, textView, euh.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
        ane.X(l, i3, null);
        l.setTextSize(1, 14.0f);
        y69.q(null, null, 2131752568, new Object[]{gj3.k(i, j)}, l);
        l.setGravity(17);
        j2.addView(l, euh.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
        w61 w61Var = new w61(null, context, true);
        w61Var.i(fj6.M0(2131752569, null), false, true);
        j2.addView(w61Var, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
        h.Q = j2;
        w61Var.setOnClickListener(new wi(i, w61Var, h, j));
        h.D();
        h.show();
    }

    public static ze j(Context context, ule uleVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        String M0 = fj6.M0(2131754196, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = M0;
        int i = yle.F5;
        alertDialog$Builder.l(2131624136, 72, yle.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(fj6.M0(2131746832, null), new mi(context, (byte) 1));
        alertDialog$Builder.g(fj6.M0(2131751695, null), null);
        return zeVar;
    }

    public static void j0(String str, e eVar) {
        String G;
        if (str != null && str.startsWith("FLOOD_WAIT") && eVar != null && eVar.getParentActivity() != null) {
            int intValue = Utilities.A(str).intValue();
            if (intValue < 60) {
                G = fj6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = fj6.G(intValue / 60, "Minutes", new Object[0]);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = fj6.M0(2131689472, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.a0("FloodWaitTime", null, 2131750604, G);
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            eVar.showDialog(zeVar, true, null);
        }
    }

    public static void k(Context context, ule uleVar, ok okVar) {
        int v0;
        int v02;
        int v03;
        int v04;
        int v05;
        if (context == null) {
            return;
        }
        int i = yle.d5;
        if (uleVar != null) {
            v0 = uleVar.f(i);
            v02 = uleVar.f(yle.b5);
            uleVar.f(yle.sj);
            uleVar.f(yle.wj);
            uleVar.f(yle.y8);
            uleVar.f(yle.A8);
            uleVar.f(yle.c6);
            v03 = uleVar.f(yle.Bi);
            v04 = uleVar.f(yle.xi);
            v05 = uleVar.f(yle.zi);
        } else {
            v0 = yle.v0(null, i, false);
            v02 = yle.v0(null, yle.b5, false);
            yle.v0(null, yle.sj, false);
            yle.v0(null, yle.wj, false);
            yle.v0(null, yle.y8, false);
            yle.v0(null, yle.A8, false);
            yle.v0(null, yle.c6, false);
            v03 = yle.v0(null, yle.Bi, false);
            v04 = yle.v0(null, yle.xi, false);
            v05 = yle.v0(null, yle.zi, false);
        }
        int i2 = v04;
        int i3 = v05;
        int i4 = v02;
        int i5 = v03;
        j75 j75Var = new j75(context, uleVar);
        ((dz0) j75Var.b).x0 = false;
        int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        ak akVar = new ak(context, uleVar, iArr);
        akVar.setMinValue(0);
        akVar.setMaxValue(16);
        akVar.setTextColor(v0);
        akVar.setValue(0);
        akVar.setFormatter(new hi(iArr, (byte) 0));
        bk bkVar = new bk(context, akVar, (byte) 0);
        bkVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        bkVar.addView(frameLayout, euh.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131753831, null));
        textView.setTextColor(v0);
        eu2.t(textView, 1, 20.0f);
        frameLayout.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new q8((byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        bkVar.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ck ckVar = new ck(context, true, true, false, (byte) 0);
        linearLayout.addView(akVar, euh.l(1.0f, 0, 270));
        ckVar.setPadding(0, 0, 0, 0);
        ckVar.setGravity(17);
        ckVar.setTextColor(i5);
        ckVar.setTextSize(nm.M(14.0f));
        ckVar.setTypeface(nm.o());
        int M = nm.M(8.0f);
        ckVar.setBackgroundDrawable(yle.h0(M, M, M, M, i2, i3, i3));
        bkVar.addView(ckVar, euh.t(-1, 48, 83, 16, 15, 16, 16));
        ckVar.setText(fj6.M0(2131751357, null));
        akVar.setOnValueChangedListener(new l0(ckVar, (byte) 17));
        ckVar.setOnClickListener(new th(iArr, akVar, okVar, j75Var, (byte) 1));
        dz0 dz0Var = (dz0) j75Var.b;
        dz0Var.Q = bkVar;
        dz0Var.show();
        dz0Var.p0(i4);
        dz0Var.E(i4);
    }

    public static void k0(Context context, ule uleVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
        TLObject f2 = mk7.w1(i).f2(j);
        LinearLayout j2 = y69.j(context, 1);
        j2.addView(new v3b(context, starGift, f2), euh.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(context);
        ane.X(textView, yle.d5, uleVar);
        textView.setTextSize(1, 16.0f);
        y69.q(null, null, 2131749265, new Object[]{gj3.G(null, null, f2)}, textView);
        j2.addView(textView, euh.t(-1, -2, 48, 24, 0, 24, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        alertDialog$Builder.n(j2);
        alertDialog$Builder.j(fj6.M0(2131749266, null), new cg(runnable, (byte) 1));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    public static j75 l(Context context, String str, String str2, osb osbVar, ubf ubfVar, Runnable runnable, boolean z, boolean z2, ule uleVar) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        j75 j75Var = new j75(context, uleVar);
        ((dz0) j75Var.b).x0 = false;
        c08 c08Var = new c08(context, uleVar);
        c08Var.setTextOffset(nm.M(10.0f));
        c08Var.setItemCount(5);
        c08 c08Var2 = new c08(context, uleVar);
        c08Var2.setItemCount(5);
        c08Var2.setTextOffset(-nm.M(10.0f));
        c08 c08Var3 = new c08(context, uleVar);
        c08Var3.setItemCount(5);
        c08Var3.setTextOffset(-nm.M(24.0f));
        tj tjVar = new tj(context, c08Var, c08Var2, c08Var3, (byte) 0);
        tjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        tjVar.addView(frameLayout, euh.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        sh4.w(textView, yle.d5, uleVar, 1, 20.0f);
        frameLayout.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new q8((byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        tjVar.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1) - 149;
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i4 = calendar.get(5);
        int i5 = calendar.get(2);
        int i6 = calendar.get(1);
        int i7 = i6 + 1;
        wf wfVar = new wf(c08Var3, i7, c08Var, c08Var2, i6, i5, i4);
        System.currentTimeMillis();
        yb ybVar = new yb(context, (byte) 6);
        linearLayout.addView(c08Var, euh.l(0.25f, 0, 270));
        c08Var.setMinValue(1);
        c08Var.setMaxValue(31);
        c08Var.setWrapSelectorWheel(false);
        c08Var.setFormatter(new pb3((byte) 17));
        l0 l0Var = new l0(wfVar, (byte) 11);
        c08Var.setOnScrollListener(l0Var);
        c08Var2.setMinValue(0);
        c08Var2.setMaxValue(11);
        c08Var2.setWrapSelectorWheel(false);
        linearLayout.addView(c08Var2, euh.l(0.5f, 0, 270));
        c08Var2.setFormatter(new pb3((byte) 18));
        c08Var2.setOnScrollListener(l0Var);
        c08Var3.setMinValue(i3);
        c08Var3.setMaxValue(i7);
        c08Var3.setWrapSelectorWheel(false);
        c08Var3.setFormatter(new xf(i7, (byte) 0));
        linearLayout.addView(c08Var3, euh.l(0.25f, 0, 270));
        c08Var3.setOnScrollListener(l0Var);
        if (osbVar != null) {
            c08Var.setValue(osbVar.day);
            c08Var2.setValue(osbVar.month - 1);
            if ((osbVar.flags & 1) != 0) {
                c08Var3.setValue(osbVar.year);
            } else {
                c08Var3.setValue(i7);
            }
        } else {
            c08Var.setValue(calendar.get(5));
            c08Var2.setValue(calendar.get(2));
            c08Var3.setValue(i7);
        }
        wfVar.run();
        if (runnable != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            od6 od6Var = new od6(context, null);
            od6Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
            od6Var.setTextSize(1, 13.0f);
            ane.X(od6Var, yle.k5, uleVar);
            ane.G(od6Var, yle.Rc, uleVar);
            od6Var.setGravity(17);
            frameLayout2.addView(od6Var, euh.e(-2, -2, 17));
            tjVar.addView(frameLayout2, euh.o(-1, -2));
            int i8 = t9f.w0;
            xe xeVar = new xe(i8, od6Var, (byte) 1);
            xeVar.run();
            ex7.f(i8).h(frameLayout2, ex7.m0, new ng2(xeVar, (byte) 2));
            jx2.r(i8).D(false);
        }
        if (z) {
            w61 w61Var = new w61(uleVar, context, false);
            w61Var.i(fj6.M0(2131751593, null), false, true);
            w61Var.setOnClickListener(new yf(c08Var3, i7, wfVar, (byte) 0));
            tjVar.addView(w61Var, euh.t(-1, 48, 83, 16, 15, 16, 4));
        }
        ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        ybVar.setGravity(17);
        ane.X(ybVar, yle.Bi, uleVar);
        ybVar.setTextSize(1, 14.0f);
        ybVar.setTypeface(nm.o());
        ybVar.setText(str2);
        int M = nm.M(24.0f);
        int i9 = yle.xi;
        int u0 = yle.u0(i9, uleVar);
        int i10 = yle.zi;
        int u02 = yle.u0(i10, uleVar);
        qw9 h0 = yle.h0(M, M, M, M, u0, u02, u02);
        wme M2 = ane.M(i9);
        wme M3 = ane.M(i10);
        ybVar.setBackground(h0);
        ane.j(ybVar, h0, M2, M3, uleVar);
        u0i.b(ybVar, 0.02f, 1.2f);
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
        tjVar.addView(ybVar, euh.t(-1, 48, 83, 16, i, 16, i2));
        ybVar.setOnClickListener(new zf(c08Var, c08Var2, c08Var3, i7, j75Var, ubfVar));
        if (z2) {
            w61 w61Var2 = new w61(uleVar, context, false);
            w61Var2.i(fj6.M0(2131753669, null), false, true);
            w61Var2.f();
            w61Var2.setOnClickListener(new s(j75Var, ubfVar, (byte) 13));
            tjVar.addView(w61Var2, euh.t(-1, 48, 83, 16, 4, 16, 16));
        }
        ((dz0) j75Var.b).Q = tjVar;
        return j75Var;
    }

    public static void l0(Context context, ule uleVar, String str, boolean z, final nbf nbfVar) {
        int i;
        if (!nm.G1(context)) {
            return;
        }
        final ze[] zeVarArr = new ze[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        String M0 = fj6.M0(2131747311, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 14.0f);
        int i2 = yle.d5;
        ane.X(textView, i2, uleVar);
        textView.setGravity(17);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(nm.M(14.0f), nm.M(12.0f), nm.M(14.0f), nm.M(12.0f));
        ShapeDrawable Z = yle.Z(nm.M(22.0f), yle.q1(0.06f, yle.u0(i2, uleVar)));
        wme K = ane.K(0.06f, i2);
        textView.setBackground(Z);
        ane.j(textView, Z, K, null, uleVar);
        final oi2 oi2Var = new oi2(1, uleVar, context);
        oi2Var.setMultiline(true);
        oi2Var.getTextView().getLayoutParams().width = -1;
        oi2Var.getTextView().setSingleLine(false);
        oi2Var.getTextView().setMaxLines(3);
        oi2Var.getTextView().setTextSize(1, 16.0f);
        if (z) {
            i = 2131752820;
        } else {
            i = 2131752819;
        }
        oi2Var.e(fj6.M0(i, null), "", false, false, false);
        oi2Var.setOnClickListener(new aj(oi2Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView, euh.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
        linearLayout.addView(oi2Var, euh.t(-1, -2, 3, 8, 6, 8, 4));
        alertDialog$Builder.n(linearLayout);
        zeVar.a = Math.min(nm.M(320.0f), (nm.q.x * 85) / 100);
        alertDialog$Builder.j(fj6.M0(2131747349, null), new re() {
            @Override
            public final void u(ze zeVar2, int i3) {
                byte b = r4;
                ze[] zeVarArr2 = zeVarArr;
                oi2 oi2Var2 = oi2Var;
                nbf nbfVar2 = nbfVar;
                switch (b) {
                    case 0:
                        nbfVar2.a(Boolean.TRUE, Boolean.valueOf(oi2Var2.b()));
                        ze zeVar3 = zeVarArr2[0];
                        if (zeVar3 != null) {
                            zeVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        nbfVar2.a(Boolean.FALSE, Boolean.valueOf(oi2Var2.b()));
                        ze zeVar4 = zeVarArr2[0];
                        if (zeVar4 != null) {
                            zeVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        alertDialog$Builder.g(fj6.M0(2131752532, null), new re() {
            @Override
            public final void u(ze zeVar2, int i3) {
                byte b = r4;
                ze[] zeVarArr2 = zeVarArr;
                oi2 oi2Var2 = oi2Var;
                nbf nbfVar2 = nbfVar;
                switch (b) {
                    case 0:
                        nbfVar2.a(Boolean.TRUE, Boolean.valueOf(oi2Var2.b()));
                        ze zeVar3 = zeVarArr2[0];
                        if (zeVar3 != null) {
                            zeVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        nbfVar2.a(Boolean.FALSE, Boolean.valueOf(oi2Var2.b()));
                        ze zeVar4 = zeVarArr2[0];
                        if (zeVar4 != null) {
                            zeVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        zeVarArr[0] = alertDialog$Builder.o();
    }

    public static void m(e eVar, k2d k2dVar, Runnable runnable, Runnable runnable2) {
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
        ik ikVar = new ik(context, null, (byte) 0);
        ex7.i(ikVar);
        ane.X(ikVar, yle.d5, null);
        ane.G(ikVar, yle.Rc, null);
        ikVar.setTextSize(1, 16.0f);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ikVar.setGravity(i | 48);
        FrameLayout frameLayout = new FrameLayout(context);
        ze zeVar = alertDialog$Builder.a;
        zeVar.K = (byte) 6;
        alertDialog$Builder.n(frameLayout);
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.s(nm.M(18.0f));
        cg0 cg0Var = new cg0(context);
        cg0Var.setRoundRadius(nm.M(20.0f));
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(cg0Var, euh.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        bwa bwaVar = new bwa(context);
        ane.W(bwaVar, yle.y8, null);
        bwaVar.setTextSize(20);
        bwaVar.setTypeface(nm.o());
        if (fj6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        bwaVar.setGravity(i3 | 16);
        bwaVar.setEllipsizeByGradient(true);
        bwaVar.l(k2dVar.first_name, false);
        if (k2dVar.scam) {
            bwaVar.i(yle.d1);
        } else if (k2dVar.fake) {
            bwaVar.i(yle.e1);
        } else if (k2dVar.verified) {
            Drawable e = h50.e(context, 2131232831);
            int i11 = yle.t9;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ane.x(bwaVar, e, i11, null, mode);
            Drawable e2 = h50.e(context, 2131232832);
            ane.x(bwaVar, e2, yle.u9, null, mode);
            bwaVar.i(new wo2(e, e2));
        }
        TextView textView = new TextView(context);
        ane.X(textView, yle.g5, null);
        nu8.x(textView, 1, 14.0f, 1, 1);
        textView.setSingleLine(true);
        if (fj6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new bg(k2dVar, eVar, alertDialog$Builder, (byte) 0));
        SpannableString valueOf = SpannableString.valueOf(fj6.M0(2131747936, null).concat("  "));
        to2 to2Var = new to2(2131230879, 0);
        to2Var.n = 1;
        to2Var.c(nm.M(10.0f));
        valueOf.setSpan(to2Var, valueOf.length() - 1, valueOf.length(), 33);
        textView.setText(valueOf);
        boolean z = fj6.a0;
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
        frameLayout.addView(bwaVar, euh.d(-1, -2.0f, i12, f, 0.0f, i7, 0.0f));
        boolean z2 = fj6.a0;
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
        frameLayout.addView(textView, euh.d(-1, -2.0f, i14, f2, 24.0f, i13, 0.0f));
        if (fj6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        frameLayout.addView(ikVar, euh.d(-2, -2.0f, i10 | 48, 24.0f, 57.0f, 24.0f, 1.0f));
        if (faf.B(k2dVar)) {
            sd0Var.p = 0.8f;
            sd0Var.f(12);
            r5 = 0;
            cg0Var.m(null, null, sd0Var, k2dVar);
        } else {
            r5 = 0;
            sd0Var.p = 1.0f;
            eVar.getCurrentAccount();
            sd0Var.p(k2dVar);
            cg0Var.g(k2dVar, sd0Var);
        }
        alertDialog$Builder.j(fj6.M0(2131744335, r5), new cg(runnable, (byte) 0));
        alertDialog$Builder.g(fj6.M0(2131752532, r5), r5);
        eVar.showDialog(zeVar, false, new dg(runnable2, (byte) 0));
        ikVar.setText(nm.S2(fj6.M0(2131752839, r5), -1, 0, new eg(zeVar, context, (byte) 0), r5));
    }

    public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, e21 e21Var, d5d d5dVar, ule uleVar) {
        String scheme;
        boolean z5;
        boolean z6;
        if (!nm.G1(context)) {
            return;
        }
        if (str == null) {
            scheme = null;
        } else {
            scheme = Uri.parse(str).getScheme();
        }
        if (!f21.h(str) && z3 && !"mailto".equalsIgnoreCase(scheme)) {
            String d = f21.d(str, z);
            lg2 lg2Var = new lg2(context, str, j, z2, e21Var);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
            String M0 = fj6.M0(2131747311, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            TextView textView = new TextView(context);
            textView.setText(d);
            textView.setTextSize(1, 14.0f);
            int i = yle.d5;
            ane.X(textView, i, uleVar);
            textView.setGravity(17);
            textView.setMaxLines(5);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(nm.M(14.0f), nm.M(12.0f), nm.M(14.0f), nm.M(12.0f));
            ShapeDrawable Z = yle.Z(nm.M(22.0f), yle.q1(0.06f, yle.u0(i, uleVar)));
            wme K = ane.K(0.06f, i);
            textView.setBackground(Z);
            ane.j(textView, Z, K, null, uleVar);
            LinearLayout j2 = y69.j(context, 1);
            j2.addView(textView, euh.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
            int i2 = mzf.f;
            if (d5dVar != null && (d5dVar.site_name != null || d5dVar.title != null || d5dVar.description != null || d5dVar.photo != null || d5dVar.document != null)) {
                mzf mzfVar = new mzf(context, uleVar);
                mzfVar.setWebPage(d5dVar);
                j2.addView(mzfVar, euh.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
            }
            alertDialog$Builder.n(j2);
            zeVar.a = Math.min(nm.M(320.0f), (nm.q.x * 85) / 100);
            alertDialog$Builder.j(fj6.M0(2131747349, null), new l0(lg2Var, (byte) 18));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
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
        f21.t(context, parse, z5, z2, z6, e21Var, null, false, true, false, false);
    }

    public static void n(org.telegram.ui.ActionBar.e r30, java.util.concurrent.atomic.AtomicBoolean r31, defpackage.k2d r32, java.lang.Runnable r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk.n(org.telegram.ui.ActionBar.e, java.util.concurrent.atomic.AtomicBoolean, k2d, java.lang.Runnable):void");
    }

    public static void n0(e eVar, String str, boolean z, boolean z2) {
        o0(eVar, str, z, true, z2, false, null, null, null);
    }

    public static j75 o(Activity activity, vm7 vm7Var, ule uleVar) {
        if (activity == null) {
            return null;
        }
        j75 j75Var = new j75(activity, uleVar);
        ((dz0) j75Var.b).x0 = false;
        c08 c08Var = new c08(activity, uleVar);
        c08Var.setTextOffset(nm.M(10.0f));
        c08Var.setItemCount(5);
        c08 c08Var2 = new c08(activity, uleVar);
        c08Var2.setItemCount(5);
        c08Var2.setTextOffset(-nm.M(10.0f));
        c08 c08Var3 = new c08(activity, uleVar);
        c08Var3.setItemCount(5);
        c08Var3.setTextOffset(-nm.M(24.0f));
        tj tjVar = new tj(activity, c08Var, c08Var2, c08Var3, (byte) 1);
        tjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        tjVar.addView(frameLayout, euh.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(activity);
        textView.setText(fj6.M0(2131752055, null));
        sh4.w(textView, yle.d5, uleVar, 1, 20.0f);
        frameLayout.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new q8((byte) 10));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        tjVar.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        System.currentTimeMillis();
        yb ybVar = new yb(activity, (byte) 11);
        linearLayout.addView(c08Var, euh.l(0.25f, 0, 270));
        c08Var.setMinValue(1);
        c08Var.setMaxValue(31);
        c08Var.setWrapSelectorWheel(false);
        c08Var.setFormatter(new sh((byte) 12));
        ih ihVar = new ih(c08Var, c08Var2, c08Var3, (byte) 2);
        c08Var.setOnValueChangedListener(ihVar);
        c08Var2.setMinValue(0);
        c08Var2.setMaxValue(11);
        c08Var2.setWrapSelectorWheel(false);
        linearLayout.addView(c08Var2, euh.l(0.5f, 0, 270));
        c08Var2.setFormatter(new sh((byte) 13));
        c08Var2.setOnValueChangedListener(ihVar);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(1);
        c08Var3.setMinValue(i);
        c08Var3.setMaxValue(i2);
        c08Var3.setWrapSelectorWheel(false);
        c08Var3.setFormatter(new sh((byte) 14));
        linearLayout.addView(c08Var3, euh.l(0.25f, 0, 270));
        c08Var3.setOnValueChangedListener(ihVar);
        c08Var.setValue(31);
        c08Var2.setValue(12);
        c08Var3.setValue(i2);
        b(c08Var, c08Var2, c08Var3);
        ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        ybVar.setGravity(17);
        ane.X(ybVar, yle.Bi, uleVar);
        ybVar.setTextSize(1, 14.0f);
        ybVar.setTypeface(nm.o());
        ybVar.setText(fj6.M0(2131748707, null));
        int M = nm.M(8.0f);
        int i3 = yle.xi;
        int u0 = yle.u0(i3, uleVar);
        int i4 = yle.zi;
        int u02 = yle.u0(i4, uleVar);
        qw9 h0 = yle.h0(M, M, M, M, u0, u02, u02);
        wme M2 = ane.M(i3);
        wme M3 = ane.M(i4);
        ybVar.setBackground(h0);
        ane.j(ybVar, h0, M2, M3, uleVar);
        tjVar.addView(ybVar, euh.t(-1, 48, 83, 16, 15, 16, 16));
        ybVar.setOnClickListener(new oh(c08Var, c08Var2, c08Var3, calendar, vm7Var, j75Var, (byte) 2));
        ((dz0) j75Var.b).Q = tjVar;
        return j75Var;
    }

    public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, e21 e21Var, d5d d5dVar, ule uleVar) {
        long j;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (eVar instanceof yv1) {
                j = ((yv1) eVar).E8;
            } else {
                j = 0;
            }
            m0(eVar.getParentActivity(), str, z, z2, z3, z4, j, e21Var, d5dVar, uleVar);
        }
    }

    public static void p(e eVar, k2d k2dVar, boolean z) {
        String M0;
        String a0;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (eVar.getParentActivity() != null && k2dVar != null && !faf.z(k2dVar) && t9f.h(eVar.getCurrentAccount()).e() != k2dVar.id) {
            eVar.getCurrentAccount();
            Activity parentActivity = eVar.getParentActivity();
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            if (z) {
                M0 = fj6.M0(2131743024, null);
                a0 = fj6.a0("VideoCallAlert", null, 2131743025, faf.r(k2dVar));
            } else {
                M0 = fj6.M0(2131752574, null);
                a0 = fj6.a0("CallAlert", null, 2131752575, faf.r(k2dVar));
            }
            int i6 = 3;
            yb ybVar = new yb(parentActivity, (byte) 3);
            ex7.i(ybVar);
            ane.X(ybVar, yle.d5, null);
            ybVar.setTextSize(1, 16.0f);
            if (fj6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            ybVar.setGravity(i | 48);
            ybVar.setText(nm.X2(a0));
            sd0 sd0Var = new sd0((ule) null);
            sd0Var.s(nm.M(12.0f));
            sd0Var.p = 1.0f;
            eVar.getCurrentAccount();
            sd0Var.p(k2dVar);
            cg0 cg0Var = new cg0(parentActivity);
            cg0Var.setRoundRadius(nm.M(20.0f));
            cg0Var.g(k2dVar, sd0Var);
            if (fj6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            frameLayout.addView(cg0Var, euh.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView = new TextView(parentActivity);
            sh4.w(textView, yle.y8, null, 1, 20.0f);
            textView.setLines(1);
            textView.setMaxLines(1);
            textView.setSingleLine(true);
            if (fj6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView.setGravity(i3 | 16);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setText(M0);
            boolean z2 = fj6.a0;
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
            frameLayout.addView(textView, euh.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
            if (fj6.a0) {
                i6 = 5;
            }
            frameLayout.addView(ybVar, euh.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(fj6.M0(2131752577, null), new ii(eVar, k2dVar, z, (byte) 0));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            eVar.showDialog(alertDialog$Builder.a);
        }
    }

    public static void p0(Activity activity, int i, Runnable runnable, boolean z, ule uleVar) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = mk7.w1(i).l3;
        if ((i2 & 1) != 0) {
            h50.t(null, 2131748292, arrayList, 0, arrayList2);
        }
        if ((i2 & 2) != 0) {
            h50.t(null, 2131748294, arrayList, 1, arrayList2);
        }
        if ((i2 & 4) != 0) {
            h50.t(null, 2131748290, arrayList, 3, arrayList2);
        }
        arrayList.add(fj6.M0(2131748293, null));
        arrayList2.add(2);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, activity);
        alertDialog$Builder.a.V = fj6.M0(2131748291, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            qc9 qc9Var = new qc9(activity, uleVar);
            qc9Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            qc9Var.setTag(Integer.valueOf(i3));
            a(qc9Var, yle.a7, yle.y5, null);
            CharSequence charSequence = (CharSequence) arrayList.get(i3);
            if (apa.j0 == ((Integer) arrayList2.get(i3)).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            qc9Var.b(charSequence, z2);
            int i4 = yle.c6;
            qw9 d0 = yle.d0(yle.v0(null, i4, false), 2, -1);
            wme M = ane.M(i4);
            qc9Var.setBackground(d0);
            ane.j(qc9Var, d0, null, M, null);
            linearLayout.addView(qc9Var);
            qc9Var.setOnClickListener(new b0(arrayList2, runnable, alertDialog$Builder, (byte) 2));
        }
        if (!z) {
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        }
        ze o = alertDialog$Builder.o();
        if (z) {
            o.setCanceledOnTouchOutside(false);
        }
    }

    public static void q(org.telegram.ui.ActionBar.e r31, int r32, defpackage.k2d r33, defpackage.bxb r34, boolean r35, defpackage.tm7 r36, defpackage.ule r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk.q(org.telegram.ui.ActionBar.e, int, k2d, bxb, boolean, tm7, ule):void");
    }

    public static void q0(int i, ule uleVar, e eVar) {
        if (i != 0 && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, eVar.getParentActivity());
            String M0 = fj6.M0(2131743331, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            if (i == 1) {
                zeVar.X = fj6.M0(2131751010, null);
            } else if (i == 2) {
                zeVar.X = fj6.M0(2131751022, null);
            } else if (i == 3) {
                zeVar.X = fj6.M0(2131751016, null);
            } else if (i == 4) {
                zeVar.X = fj6.M0(2131751009, null);
            } else if (i == 5) {
                zeVar.X = fj6.M0(2131751021, null);
            } else if (i == 6) {
                zeVar.X = fj6.M0(2131751015, null);
            } else if (i == 7) {
                zeVar.X = fj6.M0(2131751013, null);
            } else if (i == 8) {
                zeVar.X = fj6.M0(2131751014, null);
            } else if (i == 9) {
                zeVar.X = fj6.M0(2131751005, null);
            } else if (i == 10) {
                zeVar.X = fj6.M0(2131751017, null);
            } else if (i == 11) {
                zeVar.X = fj6.M0(2131751006, null);
            } else if (i == 12) {
                zeVar.X = fj6.M0(2131751018, null);
            } else if (i == 13) {
                zeVar.X = fj6.M0(2131751003, null);
            } else if (i == 14) {
                zeVar.X = fj6.M0(2131751004, null);
            } else if (i == 15) {
                zeVar.X = fj6.M0(2131751011, null);
            } else if (i == 16) {
                zeVar.X = fj6.M0(2131751012, null);
            } else if (i == 17) {
                zeVar.X = fj6.M0(2131751023, null);
            } else if (i == 18) {
                zeVar.X = fj6.M0(2131751024, null);
            } else if (i == 19) {
                zeVar.X = fj6.M0(2131751019, null);
            } else if (i == 20) {
                zeVar.X = fj6.M0(2131751020, null);
            } else if (i == 21) {
                zeVar.X = fj6.M0(2131751007, null);
            } else if (i == 22) {
                zeVar.X = fj6.M0(2131751008, null);
            }
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            eVar.showDialog(zeVar, true, null);
        }
    }

    public static void r(e eVar, boolean z, bxb bxbVar, k2d k2dVar, boolean z2, boolean z3, boolean z4, boolean z5, tm7 tm7Var) {
        ule uleVar;
        if (eVar != null) {
            uleVar = eVar.getResourceProvider();
        } else {
            uleVar = null;
        }
        s(eVar, z, false, bxbVar, k2dVar, z2, z3, z4, z5, tm7Var, uleVar);
    }

    public static ze r0(e eVar, String str, String str2, ule uleVar) {
        if (eVar == null) {
            eVar = LaunchActivity.T();
        }
        if (str2 != null && eVar != null && eVar.getParentActivity() != null) {
            ze zeVar = L(eVar.getParentActivity(), str, str2, null, null, uleVar).a;
            eVar.showDialog(zeVar);
            return zeVar;
        }
        return null;
    }

    public static void s(final org.telegram.ui.ActionBar.e r44, final boolean r45, final boolean r46, final defpackage.bxb r47, final defpackage.k2d r48, final boolean r49, final boolean r50, boolean r51, final boolean r52, final defpackage.tm7 r53, final defpackage.ule r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk.s(org.telegram.ui.ActionBar.e, boolean, boolean, bxb, k2d, boolean, boolean, boolean, boolean, tm7, ule):void");
    }

    public static ze s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
        TextView textView;
        ze M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
        eVar.showDialog(M);
        if (z && (textView = (TextView) M.d(-1)) != null) {
            ane.X(textView, yle.k7, null);
        }
        return M;
    }

    public static ze t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, ule uleVar) {
        int i2;
        boolean z;
        SharedPreferences sharedPreferences = mk7.w1(t9f.w0).c4;
        final String p = dz7.p(j, j2, false);
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            if (sharedPreferences.contains("color_" + p)) {
                i2 = zt6.h("color_", p, sharedPreferences, -16776961);
            } else if (gj3.y(j)) {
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
        LinearLayout m = sh4.m(activity, 1);
        String[] strArr = {fj6.M0(2131751935, null), fj6.M0(2131751940, null), fj6.M0(2131751929, null), fj6.M0(2131751941, null), fj6.M0(2131751942, null), fj6.M0(2131751943, null), fj6.M0(2131751931, null), fj6.M0(2131751936, null), fj6.M0(2131751930, null)};
        final int[] iArr = {i2};
        for (int i4 = 0; i4 < 9; i4++) {
            qc9 qc9Var = new qc9(activity, uleVar);
            qc9Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            qc9Var.setTag(Integer.valueOf(i4));
            int i5 = vie.e[i4];
            qc9Var.a(i5, i5);
            String str = strArr[i4];
            if (i2 == vie.f[i4]) {
                z = true;
            } else {
                z = false;
            }
            qc9Var.b(str, z);
            m.addView(qc9Var);
            qc9Var.setOnClickListener(new eh(m, iArr));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, activity);
        String M0 = fj6.M0(2131748625, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.n(m);
        alertDialog$Builder.j(fj6.M0(2131745073, null), new re() {
            @Override
            public final void u(ze zeVar2, int i6) {
                SharedPreferences.Editor edit = mk7.w1(t9f.w0).c4.edit();
                long j3 = j;
                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                int[] iArr2 = iArr;
                if (i7 != 0) {
                    edit.putInt(h50.i("color_", p), iArr2[0]);
                    dz7.n(t9f.w0).f(j3, j2);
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
                    dz7.n(t9f.w0).g(i8);
                }
                edit.commit();
                runnable.run();
            }
        });
        alertDialog$Builder.h(fj6.M0(2131748624, null), new ch(j, i, runnable, (byte) 1));
        if (i3 != 0) {
            alertDialog$Builder.g(fj6.M0(2131751523, null), new n(p, runnable, (byte) 2));
        }
        return zeVar;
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
        String M0 = fj6.M0(2131751711, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.a0("ContactNotRegistered", null, 2131751712, jx2.m(0, str, str2));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.j(fj6.M0(2131748816, null), new ng((byte) 0, str3, eVar));
        eVar.showDialog(zeVar);
    }

    public static ze u0(Context context, String str, boolean z) {
        if (context == null || str == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = fj6.M0(2131689472, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = str;
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        if (z) {
            alertDialog$Builder.g(fj6.M0(2131743236, null), new mi(context, (byte) 0));
        }
        return alertDialog$Builder.o();
    }

    public static AlertDialog$Builder v(Activity activity, final vm7 vm7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        int i = yle.F5;
        alertDialog$Builder.l(2131624138, 72, yle.v0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.a.X = nm.X2(fj6.M0(2131751697, null));
        alertDialog$Builder.j(fj6.M0(2131751696, null), new re() {
            @Override
            public final void u(ze zeVar, int i2) {
                byte b = r2;
                vm7 vm7Var2 = vm7Var;
                switch (b) {
                    case 0:
                        vm7Var2.a(1);
                        return;
                    default:
                        vm7Var2.a(0);
                        return;
                }
            }
        });
        alertDialog$Builder.g(fj6.M0(2131751695, null), new re() {
            @Override
            public final void u(ze zeVar, int i2) {
                byte b = r2;
                vm7 vm7Var2 = vm7Var;
                switch (b) {
                    case 0:
                        vm7Var2.a(1);
                        return;
                    default:
                        vm7Var2.a(0);
                        return;
                }
            }
        });
        return alertDialog$Builder;
    }

    public static void v0(c08 c08Var, c08 c08Var2, c08 c08Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, c08Var2.getValue());
        calendar.set(1, c08Var3.getValue());
        c08Var.setMinValue(1);
        c08Var.setMaxValue(calendar.getActualMaximum(5));
    }

    public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, tg tgVar) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        final c08 c08Var = new c08(context, null);
        final c08 c08Var2 = new c08(context, null);
        final c08 c08Var3 = new c08(context, null);
        linearLayout.addView(c08Var2, euh.l(0.3f, 0, -2));
        c08Var2.setOnScrollListener(new zz7() {
            @Override
            public final void c(int i7) {
                byte b = r5;
                c08 c08Var4 = c08Var3;
                c08 c08Var5 = c08Var;
                c08 c08Var6 = c08Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            qk.d(c08Var6, c08Var5, c08Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            qk.d(c08Var6, c08Var5, c08Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            qk.d(c08Var6, c08Var5, c08Var4);
                            return;
                        }
                        return;
                }
            }
        });
        c08Var.setMinValue(0);
        c08Var.setMaxValue(11);
        linearLayout.addView(c08Var, euh.l(0.3f, 0, -2));
        c08Var.setFormatter(new pb3((byte) 23));
        c08Var.setOnValueChangedListener(new ih(c08Var2, c08Var, c08Var3, (byte) 0));
        c08Var.setOnScrollListener(new zz7() {
            @Override
            public final void c(int i7) {
                byte b = r5;
                c08 c08Var4 = c08Var3;
                c08 c08Var5 = c08Var;
                c08 c08Var6 = c08Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            qk.d(c08Var6, c08Var5, c08Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            qk.d(c08Var6, c08Var5, c08Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            qk.d(c08Var6, c08Var5, c08Var4);
                            return;
                        }
                        return;
                }
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        c08Var3.setMinValue(i + i7);
        c08Var3.setMaxValue(i2 + i7);
        c08Var3.setValue(i7 + i3);
        linearLayout.addView(c08Var3, euh.l(0.4f, 0, -2));
        c08Var3.setOnValueChangedListener(new ih(c08Var2, c08Var, c08Var3, (byte) 1));
        c08Var3.setOnScrollListener(new zz7() {
            @Override
            public final void c(int i72) {
                byte b = r5;
                c08 c08Var4 = c08Var3;
                c08 c08Var5 = c08Var;
                c08 c08Var6 = c08Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i72 == 0) {
                            qk.d(c08Var6, c08Var5, c08Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i72 == 0) {
                            qk.d(c08Var6, c08Var5, c08Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i72 == 0) {
                            qk.d(c08Var6, c08Var5, c08Var4);
                            return;
                        }
                        return;
                }
            }
        });
        v0(c08Var2, c08Var, c08Var3);
        if (z) {
            d(c08Var2, c08Var, c08Var3);
        }
        if (i4 != -1) {
            c08Var2.setValue(i4);
            c08Var.setValue(i5);
            c08Var3.setValue(i6);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(fj6.M0(2131745073, null), new kh(z, c08Var2, c08Var, c08Var3, tgVar));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        return alertDialog$Builder;
    }

    public static void x(Context context, String str, String str2, long j, ok okVar) {
        if (context == null) {
            return;
        }
        int v0 = yle.v0(null, yle.d5, false);
        int v02 = yle.v0(null, yle.b5, false);
        yle.v0(null, yle.sj, false);
        yle.v0(null, yle.wj, false);
        yle.v0(null, yle.y8, false);
        yle.v0(null, yle.A8, false);
        yle.v0(null, yle.c6, false);
        int v03 = yle.v0(null, yle.Bi, false);
        int v04 = yle.v0(null, yle.xi, false);
        int v05 = yle.v0(null, yle.zi, false);
        j75 j75Var = new j75(context, (ule) null);
        ((dz0) j75Var.b).x0 = false;
        c08 c08Var = new c08(context, null);
        c08Var.setTextColor(v0);
        c08Var.setTextOffset(nm.M(10.0f));
        c08Var.setItemCount(5);
        c08 c08Var2 = new c08(context, null);
        c08Var2.setItemCount(5);
        c08Var2.setTextColor(v0);
        c08Var2.setTextOffset(-nm.M(10.0f));
        c08 c08Var3 = new c08(context, null);
        c08Var3.setItemCount(5);
        c08Var3.setTextColor(v0);
        c08Var3.setTextOffset(-nm.M(34.0f));
        c08 c08Var4 = c08Var;
        lj ljVar = new lj(context, c08Var4, c08Var2, c08Var3, (byte) 2);
        ljVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ljVar.addView(frameLayout, euh.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(v0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        frameLayout.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new q8((byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ljVar.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        yb ybVar = new yb(context, (byte) 5);
        linearLayout.addView(c08Var4, euh.l(0.5f, 0, 270));
        c08Var4.setMinValue(0);
        c08Var4.setMaxValue(365);
        c08Var4.setWrapSelectorWheel(false);
        c08Var4.setFormatter(new pb3((byte) 26));
        ag agVar = new ag(c08Var4, c08Var2, c08Var3, (byte) 1);
        c08Var4.setOnValueChangedListener(agVar);
        c08Var2.setMinValue(0);
        c08Var2.setMaxValue(23);
        linearLayout.addView(c08Var2, euh.l(0.2f, 0, 270));
        c08Var2.setFormatter(new pb3((byte) 27));
        c08Var2.setOnValueChangedListener(agVar);
        c08Var3.setMinValue(0);
        c08Var3.setMaxValue(59);
        c08Var3.setValue(0);
        c08Var3.setFormatter(new pb3((byte) 28));
        linearLayout.addView(c08Var3, euh.l(0.3f, 0, 270));
        c08Var3.setOnValueChangedListener(agVar);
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
                c08Var3.setValue(calendar.get(12));
                c08Var2.setValue(calendar.get(11));
                c08Var4 = c08Var4;
                c08Var4.setValue(timeInMillis);
            } else {
                c08Var4 = c08Var4;
            }
        }
        g(null, null, 0L, 0L, 0, c08Var4, c08Var2, c08Var3);
        ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        ybVar.setGravity(17);
        ybVar.setTextColor(v03);
        ybVar.setTextSize(1, 14.0f);
        ybVar.setTypeface(nm.o());
        int M = nm.M(8.0f);
        ybVar.setBackgroundDrawable(yle.h0(M, M, M, M, v04, v05, v05));
        ybVar.setText(str2);
        ljVar.addView(ybVar, euh.t(-1, 48, 83, 16, 15, 16, 16));
        ybVar.setOnClickListener(new oh(c08Var4, c08Var2, c08Var3, calendar, okVar, j75Var, (byte) 0));
        dz0 dz0Var = (dz0) j75Var.b;
        dz0Var.Q = ljVar;
        dz0Var.show();
        dz0Var.p0(v02);
        dz0Var.E(v02);
    }

    public static void y(final org.telegram.ui.ActionBar.e r51, final defpackage.k2d r52, final defpackage.bxb r53, final org.telegram.tgnet.TLRPC.EncryptedChat r54, final defpackage.dxb r55, final long r56, final defpackage.dc7 r58, final android.util.SparseArray[] r59, final defpackage.xb7 r60, final int r61, final int r62, org.telegram.tgnet.TLRPC.ChannelParticipant[] r63, final java.lang.Runnable r64, final defpackage.hn1 r65, final defpackage.ule r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk.y(org.telegram.ui.ActionBar.e, k2d, bxb, org.telegram.tgnet.TLRPC$EncryptedChat, dxb, long, dc7, android.util.SparseArray[], xb7, int, int, org.telegram.tgnet.TLRPC$ChannelParticipant[], java.lang.Runnable, hn1, ule):void");
    }

    public static ze z(LaunchActivity launchActivity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
        String M0 = fj6.M0(2131748323, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131748324, null);
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.j(fj6.M0(2131748326, null), new gf(launchActivity, (byte) 1));
        return zeVar;
    }
}
