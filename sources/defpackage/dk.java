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
public abstract class dk {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static de A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder V2 = bm.V2(kh6.M0(2131746970, null));
        de deVar = alertDialog$Builder.a;
        deVar.U = V2;
        int i = nwb.L5;
        alertDialog$Builder.l(2131624123, 72, nwb.x0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(kh6.M0(2131746966, null), new jf(activity, (byte) 0));
        alertDialog$Builder.g(kh6.M0(2131751730, null), null);
        return deVar;
    }

    public static de B(Activity activity, boolean z, TLRPC.User user, fl7 fl7Var, iwb iwbVar) {
        int i;
        int i2;
        int x0;
        boolean z2;
        int[] iArr = new int[1];
        String[] strArr = {kh6.M0(2131745281, null), kh6.M0(2131745280, null), kh6.M0(2131745279, null), kh6.M0(2131745278, null)};
        LinearLayout l = lu2.l(activity, 1);
        l.setPadding(0, 0, 0, bm.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(kh6.M0(2131748579, null));
        } else if (user != null) {
            textView.setText(kh6.a0(null, null, 2131748576, bkc.k(user, true)));
        } else {
            textView.setText(kh6.M0(2131748577, null));
        }
        lxb.X(textView, nwb.j5, iwbVar);
        textView.setTextSize(1, 16.0f);
        int i3 = 3;
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (kh6.a0) {
            i3 = 5;
        }
        int i4 = i3 | 48;
        if (z) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        l.addView(textView, k1f.t(-2, -2, i4, 24, i2, 24, 8));
        for (int i5 = 0; i5 < 4; i5++) {
            qa9 qa9Var = new qa9(activity, iwbVar);
            qa9Var.d = (byte) 42;
            qa9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            qa9Var.setTag(Integer.valueOf(i5));
            a(qa9Var, nwb.g7, nwb.E5, iwbVar);
            String str = strArr[i5];
            if (iArr[0] == i5) {
                z2 = true;
            } else {
                z2 = false;
            }
            qa9Var.b(str, z2);
            l.addView(qa9Var);
            qa9Var.setOnClickListener(new hg(iArr, l));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, activity);
        de deVar = alertDialog$Builder.a;
        if (z) {
            deVar.S = kh6.M0(2131748578, null);
        } else {
            int i6 = nwb.L5;
            if (iwbVar != null) {
                x0 = iwbVar.g(i6);
            } else {
                x0 = nwb.x0(null, i6, false);
            }
            deVar.c0 = new rma(activity, 0);
            deVar.d0 = x0;
            deVar.e0 = -1;
            if (iwbVar == null) {
                alertDialog$Builder.m(i6, null);
            }
        }
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(kh6.M0(2131745123, null), new o(iArr, fl7Var, (byte) 7));
        alertDialog$Builder.h(kh6.M0(2131752563, null), null);
        return deVar;
    }

    public static vy0 C(final long j, final long j2, final iwb iwbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        vy0 i = js8.i(eVar.getParentActivity(), false, 1, iwbVar);
        i.O = kh6.M0(2131747590, null);
        i.P = true;
        CharSequence[] charSequenceArr = {kh6.a0("MuteFor", null, 2131748047, kh6.G(1, "Hours", new Object[0])), kh6.a0("MuteFor", null, 2131748047, kh6.G(8, "Hours", new Object[0])), kh6.a0("MuteFor", null, 2131748047, kh6.G(2, "Days", new Object[0])), kh6.M0(2131748048, null)};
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
                cx7.n(njc.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (m41.a(eVar2)) {
                    m41.z(eVar2, i3, 0, iwbVar).j();
                }
            }
        };
        i.L = charSequenceArr;
        i.K = onClickListener;
        return i;
    }

    public static void D(Context context, iwb iwbVar, bk bkVar) {
        int x0;
        int x02;
        int x03;
        int x04;
        int x05;
        if (context == null) {
            return;
        }
        int i = nwb.j5;
        if (iwbVar != null) {
            x0 = iwbVar.g(i);
            x02 = iwbVar.g(nwb.h5);
            iwbVar.g(nwb.yj);
            iwbVar.g(nwb.Cj);
            iwbVar.g(nwb.E8);
            iwbVar.g(nwb.G8);
            iwbVar.g(nwb.i6);
            x03 = iwbVar.g(nwb.Hi);
            x04 = iwbVar.g(nwb.Di);
            x05 = iwbVar.g(nwb.Fi);
        } else {
            x0 = nwb.x0(null, i, false);
            x02 = nwb.x0(null, nwb.h5, false);
            nwb.x0(null, nwb.yj, false);
            nwb.x0(null, nwb.Cj, false);
            nwb.x0(null, nwb.E8, false);
            nwb.x0(null, nwb.G8, false);
            nwb.x0(null, nwb.i6, false);
            x03 = nwb.x0(null, nwb.Hi, false);
            x04 = nwb.x0(null, nwb.Di, false);
            x05 = nwb.x0(null, nwb.Fi, false);
        }
        int i2 = x04;
        int i3 = x05;
        oo6 oo6Var = new oo6(context, iwbVar);
        ((vy0) oo6Var.a).u0 = false;
        int[] iArr = {30, 60, 120, 180, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        qj qjVar = new qj(context, iwbVar, iArr);
        qjVar.setMinValue(0);
        qjVar.setMaxValue(20);
        qjVar.setTextColor(x0);
        qjVar.setValue(0);
        qjVar.setFormatter(new jh(iArr, (byte) 1));
        lj ljVar = new lj(context, qjVar, (byte) 1);
        ljVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ljVar.addView(frameLayout, k1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131748045, null));
        textView.setTextColor(x0);
        lu2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, k1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ljVar.addView(linearLayout, k1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        ac acVar = new ac(context, (byte) 6);
        linearLayout.addView(qjVar, k1f.l(1.0f, 0, 270));
        qjVar.setOnValueChangedListener(new vg((byte) 18));
        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(x03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(bm.o());
        int M = bm.M(8.0f);
        acVar.setBackgroundDrawable(nwb.i0(M, M, M, M, i2, i3, i3));
        acVar.setText(kh6.M0(2131753851, null));
        ljVar.addView(acVar, k1f.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new wg(iArr, qjVar, bkVar, oo6Var, (byte) 2));
        vy0 vy0Var = (vy0) oo6Var.a;
        vy0Var.N = ljVar;
        vy0Var.show();
        vy0Var.o0(x02);
        vy0Var.H(x02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        HashMap hashMap = new HashMap();
        int i = nwb.L5;
        hashMap.put("info1", Integer.valueOf(nwb.x0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(nwb.x0(null, i, false)));
        alertDialog$Builder.l(2131624111, 52, nwb.x0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        deVar.X = true;
        alertDialog$Builder.j(kh6.M0(2131751999, null), null);
        deVar.U = str2;
        return alertDialog$Builder;
    }

    public static de F(Activity activity, long j, final long j2, int i, final Runnable runnable, iwb iwbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        boolean z;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = xi7.s1(njc.t0).Z3;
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
            charSequenceArr = new String[]{kh6.M0(2131747546, null), kh6.M0(2131747548, null), kh6.M0(2131747547, null), kh6.M0(2131747549, null), kh6.M0(2131747545, null)};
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
                charSequenceArr2[0] = kh6.M0(2131747548, null);
                charSequenceArr2[1] = kh6.M0(2131747547, null);
                charSequenceArr2[c] = kh6.M0(2131747549, null);
                charSequenceArr2[3] = kh6.M0(2131747545, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = kh6.M0(2131747548, null);
            charSequenceArr22[1] = kh6.M0(2131747547, null);
            charSequenceArr22[c] = kh6.M0(2131747549, null);
            charSequenceArr22[3] = kh6.M0(2131747545, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout l = lu2.l(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, iwbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            qa9 qa9Var = new qa9(activity, iwbVar);
            qa9Var.setPadding(bm.M(4.0f), i7, bm.M(4.0f), i7);
            qa9Var.setTag(Integer.valueOf(i8));
            a(qa9Var, nwb.g7, nwb.E5, iwbVar);
            CharSequence charSequence = charSequenceArr[i8];
            if (iArr[i7] == i8) {
                z = 1;
            } else {
                z = i7;
            }
            qa9Var.b(charSequence, z);
            l.addView(qa9Var);
            qa9Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int i9;
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i10 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = xi7.s1(njc.t0).Z3.edit();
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
                        cx7.n(njc.t0).f(j4, j2);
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
                        cx7.n(njc.t0).g(i13);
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
        String M0 = kh6.M0(2131747572, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(kh6.M0(2131752563, null), null);
        return deVar;
    }

    public static void G(int i, long j, g83 g83Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            hh hhVar = new hh(i, j, g83Var, context, photo);
            vy0 vy0Var = new vy0(1, (iwb) g83Var, context, true);
            vy0Var.G();
            vy0Var.O = kh6.M0(2131745876, null);
            vy0Var.P = true;
            ih ihVar = new ih(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, g83Var, hhVar, (byte) 0);
            vy0Var.L = new CharSequence[]{kh6.M0(2131745885, null), kh6.M0(2131745891, null), kh6.M0(2131745884, null), kh6.M0(2131745893, null), kh6.M0(2131745890, null), kh6.M0(2131745888, null), kh6.M0(2131745887, null), kh6.M0(2131745889, null)};
            vy0Var.M = new int[]{2131232105, 2131232345, 2131232348, 2131232078, 2131232344, 2131232347, 2131232349, 2131232346};
            vy0Var.K = ihVar;
            vy0Var.show();
        }
    }

    public static oo6 H(final Context context, final long j, long j2, int i, boolean z, final bk bkVar, Runnable runnable, ak akVar, iwb iwbVar) {
        int i2;
        ViewGroup viewGroup;
        Context context2;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        boolean[] zArr;
        by7 by7Var;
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
        nf7 nf7Var;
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
        long e = njc.h(njc.t0).e();
        final oo6 oo6Var = new oo6(context, iwbVar);
        ((vy0) oo6Var.a).u0 = false;
        by7 by7Var2 = new by7(context, iwbVar);
        int i8 = akVar.a;
        int i9 = akVar.c;
        int i10 = akVar.b;
        by7Var2.setTextColor(i8);
        by7Var2.setTextOffset(bm.M(10.0f));
        by7Var2.setItemCount(5);
        final ?? by7Var3 = new by7(context, iwbVar);
        by7Var3.setWrapSelectorWheel(true);
        by7Var3.setAllItemsCount(24);
        by7Var3.setItemCount(5);
        by7Var3.setTextColor(i8);
        by7Var3.setTextOffset(-bm.M(10.0f));
        final ?? by7Var4 = new by7(context, iwbVar);
        by7Var4.setWrapSelectorWheel(true);
        by7Var4.setAllItemsCount(60);
        by7Var4.setItemCount(5);
        by7Var4.setTextColor(i8);
        by7Var4.setTextOffset(-bm.M(34.0f));
        ?? frameLayout3 = new FrameLayout(context);
        ?? uiVar = new ui(context, by7Var2, by7Var3, by7Var4, (byte) 1);
        uiVar.setClipToPadding(false);
        uiVar.setClipChildren(false);
        uiVar.setOrientation(1);
        frameLayout3.addView(uiVar, k1f.c(-1.0f, -1));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout3.addView(frameLayout4, k1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        FrameLayout frameLayout5 = new FrameLayout(context);
        uiVar.addView(frameLayout5, k1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView4 = new TextView(context);
        if (j == e) {
            i2 = 0;
            textView4.setText(kh6.M0(2131745178, null));
        } else {
            i2 = 0;
            textView4.setText(kh6.M0(2131745523, null));
        }
        textView4.setTextColor(i8);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(bm.o());
        frameLayout5.addView(textView4, k1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView4.setOnTouchListener(new r8((byte) 12));
        boolean[] zArr4 = new boolean[1];
        zArr4[i2] = true;
        if (!gi3.D(j) || j == e || (X1 = xi7.s1(njc.t0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            viewGroup = uiVar;
            context2 = context;
            frameLayout = frameLayout5;
            frameLayout2 = frameLayout4;
            zArr = zArr4;
            by7Var = by7Var2;
            j3 = e;
            i3 = -1;
            t7Var = null;
        } else {
            String k = bkc.k(X1, true);
            if (k.length() > 10) {
                i7 = i2;
                k = k.substring(i7, 10).concat("…");
            } else {
                i7 = i2;
            }
            String str = k;
            frameLayout2 = frameLayout4;
            zArr = zArr4;
            viewGroup = uiVar;
            by7Var = by7Var2;
            j3 = e;
            i3 = -1;
            t7 t7Var4 = new t7(context, null, 0, akVar.a, false, iwbVar);
            context2 = context;
            t7Var4.setLongClickEnabled(i7);
            t7Var4.setSubMenuOpenSide(2);
            t7Var4.setIcon(2131231250);
            t7Var4.setBackground(nwb.f0(i9, 1, -1));
            frameLayout = frameLayout5;
            frameLayout.addView(t7Var4, k1f.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var4.g(1, kh6.a0(null, null, 2131745514, str));
            t7Var4.setContentDescription(kh6.M0(2131754834, null));
            t7Var = t7Var4;
        }
        if (t7Var != null) {
            t7Var.setOnClickListener(new t(t7Var, akVar, (byte) 13));
            zArr2 = zArr;
            t7Var.setDelegate(new cf(bkVar, zArr2, oo6Var, (byte) 0));
        } else {
            zArr2 = zArr;
        }
        ?? imageView = new ImageView(context2);
        final ia9 ia9Var = new ia9(2131624112, bm.M(24.0f), bm.M(24.0f), true, null);
        ia9Var.F(true);
        ia9Var.h = true;
        ia9Var.start();
        ia9Var.I(40);
        ia9Var.L(40);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAnimation(ia9Var);
        imageView.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(nwb.f0(i9, 1, i3));
        frameLayout.addView(imageView, k1f.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        ?? linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ViewGroup viewGroup3 = viewGroup;
        viewGroup3.addView((View) linearLayout, k1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        final ac acVar = new ac(context2, (byte) 1);
        linearLayout.addView(by7Var, k1f.l(0.5f, 0, 270));
        by7Var.setMinValue(0);
        by7Var.setMaxValue(365);
        by7Var.setWrapSelectorWheel(false);
        by7Var.setFormatter(new e((byte) 18));
        final by7 by7Var5 = by7Var;
        final long j4 = j3;
        zx7 zx7Var = new zx7() {
            @Override
            public final void i(by7 by7Var6, int i11) {
                int i12;
                if (j4 == j) {
                    i12 = 1;
                } else {
                    i12 = 0;
                }
                dk.g(ac.this, null, 0L, 0L, i12, by7Var5, by7Var3, by7Var4);
            }
        };
        by7Var5.setOnValueChangedListener(zx7Var);
        by7Var3.setMinValue(0);
        by7Var3.setMaxValue(23);
        linearLayout.addView(by7Var3, k1f.l(0.2f, 0, 270));
        by7Var3.setFormatter(new e((byte) 20));
        by7Var3.setOnValueChangedListener(zx7Var);
        by7Var4.setMinValue(0);
        by7Var4.setMaxValue(59);
        by7Var4.setValue(0);
        by7Var4.setFormatter(new e((byte) 21));
        linearLayout.addView(by7Var4, k1f.l(0.3f, 0, 270));
        by7Var4.setOnValueChangedListener(zx7Var);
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
                by7Var4.setValue(calendar2.get(12));
                by7Var3.setValue(calendar2.get(11));
                by7Var5 = by7Var5;
                by7Var5.setValue(timeInMillis);
            } else {
                by7Var5 = by7Var5;
            }
        }
        final boolean[] zArr5 = {true};
        g(acVar, null, 0L, 0L, j4 == j ? 1 : 0, by7Var5, by7Var3, by7Var4);
        if (ConnectionsManager.getInstance(njc.t0).isTestBackend()) {
            iArr = new int[]{0, 60, 300, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            strArr = new String[]{kh6.M0(2131748235, null), "Every minute", "Every 5 minutes", kh6.M0(2131748237, null), kh6.M0(2131748234, null), kh6.M0(2131748238, null), kh6.M0(2131748236, null), kh6.M0(2131748240, null), kh6.M0(2131748239, null), kh6.M0(2131748233, null)};
            textView = null;
        } else {
            iArr = new int[]{0, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            textView = null;
            strArr = new String[]{kh6.M0(2131748235, null), kh6.M0(2131748237, null), kh6.M0(2131748234, null), kh6.M0(2131748238, null), kh6.M0(2131748236, null), kh6.M0(2131748240, null), kh6.M0(2131748239, null), kh6.M0(2131748233, null)};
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
            nf7Var = textView3;
        } else {
            ?? frameLayout6 = new FrameLayout(context2);
            int v = nwb.v(i10, nwb.r1(0.075f, i8));
            String[] strArr3 = strArr;
            int r1 = nwb.r1(0.1f, i8);
            zArr3 = zArr2;
            textView3 = new TextView(context2);
            int[] iArr4 = iArr;
            calendar = calendar2;
            textView3.setTextSize(1, 13.0f);
            textView3.setTextColor(i8);
            i5 = 0;
            textView3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
            int M = bm.M(14.0f);
            int v2 = nwb.v(v, r1);
            textView3.setBackground(nwb.i0(M, M, M, M, v, v2, v2));
            textView3.setGravity(17);
            i4 = i10;
            strArr2 = strArr3;
            nf7 nf7Var2 = new nf7(iArr4, iArr3, strArr2, textView3, (byte) 6);
            iArr2 = iArr4;
            nf7Var2.run();
            frameLayout6.addView(textView3, k1f.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ViewGroup viewGroup4 = viewGroup3;
            viewGroup4.addView((View) frameLayout6, k1f.o(-1, -2));
            t7Var2 = t7Var;
            nf7Var = nf7Var2;
            textView2 = frameLayout6;
            viewGroup2 = viewGroup4;
        }
        acVar.setPadding(bm.M(34.0f), i5, bm.M(34.0f), i5);
        acVar.setGravity(17);
        acVar.setTextColor(akVar.g);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(bm.o());
        int i11 = akVar.h;
        float[] fArr = new float[1];
        fArr[i5] = 24.0f;
        acVar.setBackground(ewb.e(i11, fArr));
        viewGroup2.addView(acVar, k1f.t(-1, 48, 83, 16, 15, 16, 16));
        int i12 = i4;
        final Calendar calendar3 = calendar;
        final boolean[] zArr6 = zArr3;
        acVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                int i13;
                zArr5[0] = false;
                if (j4 == j) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
                by7 by7Var6 = by7Var5;
                xi xiVar = by7Var3;
                yi yiVar = by7Var4;
                boolean g = dk.g(null, null, 0L, 0L, i13, by7Var6, xiVar, yiVar);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, by7Var6.getValue());
                calendar4.set(11, xiVar.getValue());
                calendar4.set(12, yiVar.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                boolean z2 = zArr6[0];
                bkVar.A((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], z2);
                ((vy0) oo6Var.a).w0.run();
            }
        });
        vy0 vy0Var2 = (vy0) oo6Var.a;
        vy0Var2.N = frameLayout3;
        vy0Var2.show();
        vy0Var2.setOnDismissListener(new qg(runnable, zArr5));
        vy0Var2.o0(i12);
        vy0Var2.H(i12);
        if (textView3 != null) {
            String[] strArr4 = strArr2;
            t7Var3 = t7Var2;
            i6 = 1;
            view = imageView;
            vy0Var = vy0Var2;
            textView3.setOnClickListener(new sh(frameLayout2, iwbVar, vy0Var, (FrameLayout) textView2, iArr2, strArr4, iArr3, (nf7) nf7Var));
        } else {
            vy0Var = vy0Var2;
            t7Var3 = t7Var2;
            i6 = 1;
            view = imageView;
        }
        final yl5[] yl5VarArr = new yl5[i6];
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
                ia9 ia9Var2 = ia9Var;
                int i18 = ia9Var2.b0;
                if (!z2) {
                    if (i18 >= 40) {
                        ia9Var2.I(0);
                    }
                    ia9Var2.L(40);
                    ia9Var2.start();
                } else {
                    if (i18 < 40) {
                        ia9Var2.I(40);
                    }
                    ia9Var2.L(80);
                    ia9Var2.start();
                }
                yl5[] yl5VarArr2 = yl5VarArr;
                yl5 yl5Var = yl5VarArr2[0];
                if (yl5Var != null) {
                    yl5Var.f(true);
                    yl5VarArr2[0] = null;
                }
                xi7 s1 = xi7.s1(njc.t0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = xi7.s1(njc.t0).M0(Long.valueOf(-j6));
                yl5 yl5Var2 = new yl5(context, 3);
                yl5VarArr2[0] = yl5Var2;
                yl5Var2.s();
                yl5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                yl5Var2.r(20.0f);
                yl5Var2.t(bm.M(12.0f), bm.M(4.0f), nwb.r1(0.25f, -16777216));
                if (we2.V(M02)) {
                    if (zArr8[0]) {
                        i17 = 2131745518;
                    } else {
                        i17 = 2131745522;
                    }
                    M0 = kh6.M0(i17, null);
                } else if (M02 == null && X12 != null) {
                    if (j6 == j4) {
                        if (zArr8[0]) {
                            i15 = 2131745515;
                        } else {
                            i15 = 2131745519;
                        }
                        M0 = kh6.M0(i15, null);
                    } else {
                        if (zArr8[0]) {
                            i14 = 2131745517;
                        } else {
                            i14 = 2131745521;
                        }
                        M0 = kh6.a0(null, null, i14, bkc.l(X12));
                    }
                } else {
                    if (zArr8[0]) {
                        i13 = 2131745516;
                    } else {
                        i13 = 2131745520;
                    }
                    M0 = kh6.M0(i13, null);
                }
                yl5Var2.u(M0);
                yl5Var2.d = 5000L;
                if (t7Var3 != null) {
                    i16 = 42;
                } else {
                    i16 = -8;
                }
                yl5Var2.o(1.0f, -(i16 + 20));
                yl5Var2.r0 = new oh(yl5Var2, (byte) 0);
                vy0 vy0Var4 = vy0Var3;
                vy0Var4.b.setClipToPadding(false);
                vy0Var4.b.setClipChildren(false);
                vy0Var4.b.addView(yl5Var2, k1f.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                yl5Var2.w();
            }
        });
        return oo6Var;
    }

    public static oo6 I(Context context, long j, bk bkVar, iwb iwbVar) {
        return H(context, j, -1L, 0, false, bkVar, null, new ak(iwbVar), iwbVar);
    }

    public static void J(Context context, long j, bk bkVar) {
        H(context, j, -1L, 0, false, bkVar, null, new ak(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, iwb iwbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        if (str == null) {
            str = kh6.M0(2131689472, null);
        }
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(kh6.M0(2131747497, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.j(str3, new oe(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static de M(Context context, iwb iwbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = charSequence;
        alertDialog$Builder.j(str2, new oe(runnable, (byte) 4));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        return deVar;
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
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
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

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, iwb iwbVar, kl7 kl7Var) {
        View view;
        iwb b1 = nwb.b1(iwbVar);
        Activity X = bm.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        de[] deVarArr = new de[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b1, context);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i2 = nwb.j5;
        lxb.X(editTextBoldCursor, i2, b1);
        lxb.D(editTextBoldCursor, nwb.Mi, b1);
        editTextBoldCursor.setHint(str3);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setInputType(147457);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setPadding(bm.M(16.0f), bm.M(11.0f), bm.M(16.0f), bm.M(11.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(nwb.q6, b1);
        if (str4 != null) {
            editTextBoldCursor.setText(str4);
        }
        editTextBoldCursor.setOnEditorActionListener(new vf(editTextBoldCursor, i, kl7Var, deVarArr, view, (byte) 0));
        editTextBoldCursor.addTextChangedListener(new aj(i, editTextBoldCursor));
        ShapeDrawable b0 = nwb.b0(bm.M(22.0f), nwb.r1(0.06f, nwb.w0(i2, b1)));
        hxb K = lxb.K(0.06f, i2);
        editTextBoldCursor.setBackground(b0);
        lxb.j(editTextBoldCursor, b0, K, null, b1);
        LinearLayout j = op9.j(context, 1);
        j.addView((View) editTextBoldCursor, k1f.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        deVar.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
        alertDialog$Builder.j(str5, new wf((Object) editTextBoldCursor, i, kl7Var, (byte) 0));
        alertDialog$Builder.g(kh6.M0(2131752563, null), new e((byte) 19));
        deVarArr[0] = deVar;
        if (eVar != null) {
            bm.X2(X, eVar.getClassGuid());
        }
        de deVar2 = deVarArr[0];
        deVar2.k0 = false;
        deVar2.setOnDismissListener(new xf(editTextBoldCursor, eVar, X, (byte) 0));
        deVarArr[0].setOnShowListener(new yf(editTextBoldCursor, (byte) 0));
        deVarArr[0].show();
        editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
    }

    public static void P(Context context, e eVar, iwb iwbVar, kl7 kl7Var) {
        O(context, eVar, kh6.M0(2131744389, null), kh6.M0(2131744396, null), kh6.M0(2131744370, null), null, 12, kh6.M0(2131751711, null), iwbVar, kl7Var);
    }

    public static oo6 Q(Context context, long j, final bk bkVar, iwb iwbVar, int i) {
        int i2;
        final int i3;
        int i4;
        int i5;
        int i6;
        int x0 = nwb.x0(null, nwb.j5, false);
        int x02 = nwb.x0(null, nwb.h5, false);
        nwb.x0(null, nwb.yj, false);
        nwb.x0(null, nwb.Cj, false);
        nwb.x0(null, nwb.E8, false);
        nwb.x0(null, nwb.G8, false);
        int i7 = nwb.i6;
        nwb.x0(null, i7, false);
        int x03 = nwb.x0(null, nwb.Hi, false);
        int x04 = nwb.x0(null, nwb.Di, false);
        nwb.x0(null, nwb.Fi, false);
        if (context == null) {
            return null;
        }
        final oo6 oo6Var = new oo6(context, iwbVar);
        ((vy0) oo6Var.a).u0 = false;
        final by7 by7Var = new by7(context, iwbVar);
        by7Var.setTextColor(x0);
        by7Var.setTextOffset(bm.M(10.0f));
        by7Var.setItemCount(5);
        final ?? by7Var2 = new by7(context, iwbVar);
        by7Var2.setWrapSelectorWheel(true);
        by7Var2.setAllItemsCount(24);
        by7Var2.setItemCount(5);
        by7Var2.setTextColor(x0);
        by7Var2.setTextOffset(-bm.M(10.0f));
        final ?? by7Var3 = new by7(context, iwbVar);
        by7Var3.setWrapSelectorWheel(true);
        by7Var3.setAllItemsCount(60);
        by7Var3.setItemCount(5);
        by7Var3.setTextColor(x0);
        by7Var3.setTextOffset(-bm.M(34.0f));
        ui uiVar = new ui(context, by7Var, by7Var2, by7Var3, (byte) 7);
        uiVar.setOrientation(1);
        LinearLayout j2 = op9.j(context, 1);
        uiVar.addView(j2, k1f.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        if (i == 1) {
            i2 = 2131743960;
        } else {
            i2 = 2131746761;
        }
        textView.setText(kh6.M0(i2, null));
        textView.setTextColor(x0);
        lu2.s(textView, 1, 20.0f);
        j2.addView(textView, k1f.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new r8((byte) 2));
        TextView textView2 = new TextView(context);
        lxb.X(textView2, nwb.z6, iwbVar);
        lu2.q(14.0f, 1, 2131746760, textView2, null);
        j2.addView(textView2, k1f.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new r8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        uiVar.addView(linearLayout, k1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i8 = calendar.get(1);
        tu2 tu2Var = xi7.s1(njc.t0).n4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = tu2Var.g(timeUnit) << 1;
        final long g2 = xi7.s1(njc.t0).n4.j.g(timeUnit) - 86400;
        final ac acVar = new ac(context, (byte) 8);
        linearLayout.addView(by7Var, k1f.l(0.5f, 0, 270));
        by7Var.setMinValue(0);
        by7Var.setMaxValue(365);
        by7Var.setWrapSelectorWheel(false);
        by7Var.setFormatter(new te(i8, (byte) 1));
        if (i == 1) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        zx7 zx7Var = new zx7() {
            @Override
            public final void i(by7 by7Var4, int i9) {
                dk.g(ac.this, null, g, g2, i3, by7Var, by7Var2, by7Var3);
            }
        };
        by7Var.setOnValueChangedListener(zx7Var);
        by7Var2.setMinValue(0);
        by7Var2.setMaxValue(23);
        linearLayout.addView((View) by7Var2, k1f.l(0.2f, 0, 270));
        by7Var2.setFormatter(new e((byte) 23));
        by7Var2.setOnValueChangedListener(zx7Var);
        by7Var3.setMinValue(0);
        by7Var3.setMaxValue(59);
        by7Var3.setValue(0);
        by7Var3.setFormatter(new e((byte) 24));
        linearLayout.addView((View) by7Var3, k1f.l(0.3f, 0, 270));
        by7Var3.setOnValueChangedListener(zx7Var);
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
                by7Var3.setValue(calendar.get(12));
                by7Var2.setValue(calendar.get(11));
                by7Var.setValue(timeInMillis);
            }
        } else {
            i4 = x02;
            i5 = i7;
        }
        final boolean[] zArr = {true};
        g(acVar, null, g, g2, i3, by7Var, by7Var2, by7Var3);
        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(x03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(bm.o());
        acVar.setBackground(ewb.e(x04, 8.0f));
        uiVar.addView(acVar, k1f.t(-1, 48, 83, 16, 15, 16, 4));
        final int i9 = i3;
        acVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i9;
                by7 by7Var4 = by7Var;
                vj vjVar = by7Var2;
                wj wjVar = by7Var3;
                boolean g3 = dk.g(null, null, j4, j5, b, by7Var4, vjVar, wjVar);
                long epochMilli = LocalDate.now().plusDays(by7Var4.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, vjVar.getValue());
                calendar2.set(12, wjVar.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                bkVar.A((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((vy0) oo6Var.a).w0.run();
            }
        });
        w7f.b(acVar, 0.02f, 1.2f);
        ac acVar2 = new ac(context, (byte) 9);
        acVar2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        acVar2.setGravity(17);
        if (i == 1) {
            i6 = 2131748206;
        } else {
            i6 = 2131746758;
        }
        acVar2.setText(kh6.M0(i6, null));
        acVar2.setTextColor(x04);
        acVar2.setTextSize(1, 14.0f);
        int M = bm.M(8.0f);
        int i10 = nwb.d6;
        int x05 = nwb.x0(null, i10, false);
        int x06 = nwb.x0(null, i5, false);
        pg0 i0 = nwb.i0(M, M, M, M, x05, x06, x06);
        hxb M2 = lxb.M(i10);
        hxb M3 = lxb.M(i5);
        acVar2.setBackground(i0);
        lxb.j(acVar2, i0, M2, M3, null);
        uiVar.addView(acVar2, k1f.t(-1, 48, 83, 16, 0, 16, 16));
        acVar2.setOnClickListener(new c0(zArr, bkVar, oo6Var, (byte) 3));
        w7f.b(acVar2, 0.02f, 1.2f);
        vy0 vy0Var = (vy0) oo6Var.a;
        vy0Var.N = uiVar;
        vy0Var.show();
        vy0Var.setOnDismissListener(new h5(zArr));
        vy0Var.o0(i4);
        vy0Var.H(i4);
        return oo6Var;
    }

    public static de R(e eVar, iwb iwbVar) {
        URLSpan[] uRLSpanArr;
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        ic6 ic6Var = new ic6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(kh6.M0(2131753970, null).replace("\n", "<br>")));
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new pj(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        ic6Var.setText(spannableString);
        ic6Var.setTextSize(1, 16.0f);
        lxb.G(ic6Var, nwb.k5, iwbVar);
        lxb.C(ic6Var, nwb.l5, iwbVar);
        ic6Var.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
        ic6Var.setMovementMethod(new xl((byte) 0));
        lxb.X(ic6Var, nwb.j5, iwbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, eVar.getParentActivity());
        alertDialog$Builder.n(ic6Var);
        String M0 = kh6.M0(2131753971, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(kh6.M0(2131753969, null), new i6(eVar, (byte) 3));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        return deVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, iwb iwbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        alertDialog$Builder.a.S = kh6.M0(2131748322, null);
        by7 by7Var = new by7(context, null);
        by7Var.setMinValue(0);
        by7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            by7Var.setValue(i);
        } else if (i == 30) {
            by7Var.setValue(16);
        } else if (i == 60) {
            by7Var.setValue(17);
        } else if (i == 3600) {
            by7Var.setValue(18);
        } else if (i == 86400) {
            by7Var.setValue(19);
        } else if (i == 604800) {
            by7Var.setValue(20);
        } else if (i == 0) {
            by7Var.setValue(0);
        }
        by7Var.setFormatter(new vg((byte) 8));
        alertDialog$Builder.n(by7Var);
        alertDialog$Builder.g(kh6.M0(2131751312, null), new o(encryptedChat, by7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, mwb mwbVar, lwb lwbVar) {
        lwb lwbVar2;
        int i2;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        ?? editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        String str2 = null;
        editTextBoldCursor.setBackground(null);
        lxb.F(editTextBoldCursor, nwb.u5, nwb.v5, nwb.q7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = kh6.M0(2131747993, null);
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.j(kh6.M0(2131751711, null), new zma((byte) 0));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(bm.V2(kh6.M0(2131751072, null)));
        } else {
            textView.setText(kh6.M0(2131751073, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(bm.M(23.0f), bm.M(12.0f), bm.M(23.0f), bm.M(6.0f));
        int i3 = nwb.j5;
        lxb.X(textView, i3, null);
        linearLayout.addView(textView, k1f.o(-1, -2));
        editTextBoldCursor.setTextSize(1, 16.0f);
        lxb.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.B(nwb.G6, null);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
        linearLayout.addView((View) editTextBoldCursor, k1f.t(-1, 36, 51, 24, 6, 24, 0));
        editTextBoldCursor.setOnEditorActionListener(new gi((byte) 0));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        k10.r(9306112, hashMap, "Berry", 14598550, "Brandy");
        k10.r(8391495, hashMap, "Cherry", 16744272, "Coral");
        k10.r(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        k10.r(14725375, hashMap, "Mauve", 16761035, "Pink");
        k10.r(16711680, hashMap, "Red", 16711807, "Rose");
        k10.r(8406555, hashMap, "Russet", 16720896, "Scarlet");
        k10.r(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        k10.r(16760576, hashMap, "Amber", 15438707, "Apricot");
        k10.r(16508850, hashMap, "Banana", 10601738, "Citrus");
        k10.r(11560192, hashMap, "Ginger", 16766720, "Gold");
        k10.r(16640272, hashMap, "Lemon", 16753920, "Orange");
        k10.r(16770484, hashMap, "Peach", 16739155, "Persimmon");
        k10.r(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        k10.r(16763004, hashMap, "Topaz", 16776960, "Yellow");
        k10.r(3688720, hashMap, "Clover", 8628829, "Cucumber");
        k10.r(5294200, hashMap, "Emerald", 11907932, "Olive");
        k10.r(65280, hashMap, "Green", 43115, "Jade");
        k10.r(2730887, hashMap, "Jungle", 12582656, "Lime");
        k10.r(776785, hashMap, "Malachite", 10026904, "Mint");
        k10.r(11394989, hashMap, "Moss", 3234721, "Azure");
        k10.r(255, hashMap, "Blue", 18347, "Cobalt");
        k10.r(5204422, hashMap, "Indigo", 96647, "Lagoon");
        k10.r(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        k10.r(128, hashMap, "Navy", 3101086, "Sapphire");
        k10.r(7788522, hashMap, "Sky", 32896, "Teal");
        k10.r(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        k10.r(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        k10.r(13148872, hashMap, "Lilac", 11894492, "Lavender");
        k10.r(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        k10.r(6684825, hashMap, "Purple", 14204888, "Thistle");
        k10.r(14315734, hashMap, "Orchid", 2361920, "Violet");
        k10.r(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        k10.r(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        k10.r(7365973, hashMap, "Coffee", 7956873, "Rum");
        k10.r(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        k10.r(12759680, hashMap, "Sand", 8924439, "Sienna");
        k10.r(7864585, hashMap, "Maple", 15787660, "Khaki");
        k10.r(12088115, hashMap, "Copper", 12144200, "Chestnut");
        k10.r(15653316, hashMap, "Almond", 16776656, "Cream");
        k10.r(12186367, hashMap, "Diamond", 11109127, "Honey");
        k10.r(16777200, hashMap, "Ivory", 15392968, "Pearl");
        k10.r(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        k10.r(16777215, hashMap, "White", 8421504, "Gray");
        k10.r(0, hashMap, "Black", 15266260, "Chrome");
        k10.r(3556687, hashMap, "Charcoal", 789277, "Ebony");
        k10.r(12632256, hashMap, "Silver", 16119285, "Smoke");
        k10.r(2499381, hashMap, "Steel", 5220413, "Apple");
        k10.r(8434628, hashMap, "Glacier", 16693933, "Melon");
        k10.r(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        if (lwbVar == null) {
            lwbVar2 = nwb.C0().i(false);
        } else {
            lwbVar2 = lwbVar;
        }
        if (lwbVar2 == null || (i2 = lwbVar2.c) == 0) {
            i2 = bm.q(nwb.r0())[0];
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
            str = j07.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        editTextBoldCursor.setText(str);
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        yf yfVar = new yf(editTextBoldCursor, (byte) 2);
        de deVar = alertDialog$Builder.a;
        deVar.setOnShowListener(yfVar);
        eVar.showDialog(deVar);
        editTextBoldCursor.requestFocus();
        deVar.d(-1).setOnClickListener(new hi(eVar, editTextBoldCursor, lwbVar, mwbVar, deVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, glc glcVar) {
        if (activity == null) {
            return;
        }
        int x0 = nwb.x0(null, nwb.j5, false);
        int x02 = nwb.x0(null, nwb.h5, false);
        nwb.x0(null, nwb.yj, false);
        nwb.x0(null, nwb.Cj, false);
        nwb.x0(null, nwb.E8, false);
        nwb.x0(null, nwb.G8, false);
        nwb.x0(null, nwb.i6, false);
        nwb.x0(null, nwb.Hi, false);
        nwb.x0(null, nwb.Di, false);
        nwb.x0(null, nwb.Fi, false);
        vy0 i4 = js8.i(activity, false, 1, null);
        i4.u0 = false;
        ?? by7Var = new by7(activity, null);
        ui uiVar = new ui(activity, by7Var);
        uiVar.setOrientation(0);
        uiVar.setWeightSum(1.0f);
        by7Var.setAllItemsCount(24);
        by7Var.setItemCount(5);
        by7Var.setTextColor(x0);
        by7Var.setGravity(5);
        by7Var.setTextOffset(-bm.M(12.0f));
        ?? by7Var2 = new by7(activity, null);
        by7Var2.setWrapSelectorWheel(true);
        by7Var2.setAllItemsCount(60);
        by7Var2.setItemCount(5);
        by7Var2.setTextColor(x0);
        by7Var2.setGravity(3);
        by7Var2.setTextOffset(bm.M(12.0f));
        final dh dhVar = new dh(i2, i3, (ti) by7Var, (vi) by7Var2, i, uiVar);
        uiVar.addView((View) by7Var, k1f.l(0.5f, 0, 270));
        by7Var.setFormatter(new vg((byte) 9));
        by7Var.setOnValueChangedListener(new zx7() {
            @Override
            public final void i(by7 by7Var3, int i5) {
                byte b = r2;
                dh dhVar2 = dhVar;
                switch (b) {
                    case 0:
                        dhVar2.a(Boolean.TRUE);
                        return;
                    default:
                        dhVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        uiVar.addView((View) by7Var2, k1f.l(0.5f, 0, 270));
        by7Var2.setFormatter(new vg((byte) 10));
        by7Var2.setOnValueChangedListener(new zx7() {
            @Override
            public final void i(by7 by7Var3, int i5) {
                byte b = r2;
                dh dhVar2 = dhVar;
                switch (b) {
                    case 0:
                        dhVar2.a(Boolean.TRUE);
                        return;
                    default:
                        dhVar2.a(Boolean.TRUE);
                        return;
                }
            }
        });
        dhVar.a(Boolean.FALSE);
        wi wiVar = new wi(activity, by7Var, by7Var2);
        wiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(x0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        frameLayout.addView(textView, k1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 8));
        wiVar.addView(frameLayout, k1f.t(-1, -2, 51, 22, 0, 0, 4));
        wiVar.addView(uiVar, k1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        l61 l61Var = new l61(null, activity, true);
        l61Var.setRoundRadius(24);
        l61Var.i(kh6.M0(2131745336, null), false, true);
        l61Var.setOnClickListener(new g5(r1, (byte) 1));
        wiVar.addView(l61Var, k1f.t(-1, 48, 0, 16, 12, 16, 12));
        i4.N = wiVar;
        i4.show();
        i4.setOnDismissListener(new xf(glcVar, by7Var, by7Var2, (byte) 1));
        i4.o0(x02);
        i4.H(x02);
        vy0[] vy0VarArr = {i4};
    }

    public static de V(Activity activity, final long j, final long j2, String str, final Runnable runnable, iwb iwbVar) {
        String[] strArr;
        boolean z;
        final String str2 = str;
        SharedPreferences sharedPreferences = xi7.s1(njc.t0).Z3;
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
            strArr = new String[]{kh6.M0(2131743201, null), kh6.M0(2131745030, null), kh6.M0(2131748458, null), kh6.M0(2131743200, null)};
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
            strArr = new String[]{kh6.M0(2131743200, null), kh6.M0(2131743201, null), kh6.M0(2131745030, null), kh6.M0(2131748458, null), kh6.M0(2131747487, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout l = lu2.l(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            qa9 qa9Var = new qa9(activity, iwbVar);
            qa9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            qa9Var.setTag(Integer.valueOf(i3));
            a(qa9Var, nwb.g7, nwb.E5, iwbVar);
            String str3 = strArr2[i3];
            if (iArr[0] == i3) {
                z = z2;
            } else {
                z = false;
            }
            qa9Var.b(str3, z);
            l.addView(qa9Var);
            qa9Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = xi7.s1(njc.t0).Z3.edit();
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
                        cx7.n(njc.t0).f(j3, j2);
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
                            cx7.n(njc.t0).g(2);
                        } else if (str4.equals("vibrate_group")) {
                            cx7.n(njc.t0).g(0);
                        } else {
                            boolean equals = str4.equals("vibrate_react");
                            int i7 = njc.t0;
                            if (equals) {
                                cx7.n(i7).g(4);
                            } else {
                                cx7.n(i7).g(1);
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
        String M0 = kh6.M0(2131743202, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(kh6.M0(2131752563, null), null);
        return deVar;
    }

    public static de W(Context context, iwb iwbVar, String[] strArr, int i, String str, String str2, vv2 vv2Var) {
        iwb iwbVar2;
        boolean z;
        int i2;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    iwbVar2 = iwbVar;
                    z = true;
                    break;
                }
            }
        }
        iwbVar2 = iwbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar2, context);
        int i3 = nwb.L5;
        alertDialog$Builder.l(i, 72, nwb.x0(null, i3, false), null);
        alertDialog$Builder.m(i3, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder V2 = bm.V2(str);
        de deVar = alertDialog$Builder.a;
        deVar.U = V2;
        if (z) {
            i2 = 2131746966;
        } else {
            i2 = 2131752883;
        }
        alertDialog$Builder.j(kh6.M0(i2, null), new ug(z, context, atomicBoolean, vv2Var, (byte) 0));
        alertDialog$Builder.g(kh6.M0(2131752878, null), new o(atomicBoolean, vv2Var, (byte) 6));
        deVar.setOnDismissListener(new bg(atomicBoolean, vv2Var, (byte) 1));
        return deVar;
    }

    public static void X(int i, long j, int i2, glc glcVar) {
        Y(i, j, i2, glcVar, 0L);
    }

    public static boolean Y(final int r24, final long r25, int r27, defpackage.glc r28, long r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk.Y(int, long, int, glc, long):boolean");
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, glc glcVar) {
        iwb g83Var;
        iwb iwbVar;
        if (arrayList.isEmpty()) {
            glcVar.a(new HashMap());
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
            long M1 = xi7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = gi3.j(xi7.s1(i).P2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            s5b.v(i, false).P.put(l, Integer.valueOf(i2));
            int i6 = (M1 > j3 ? 1 : (M1 == j3 ? 0 : -1));
            if (i6 > 0) {
                i5++;
            }
            if (i6 > 0 && z && xi7.s1(i).a4.getLong(js8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i7 = i3;
        long max = j2 * Math.max(1, i2);
        if (!z && max > 0) {
            Activity v0 = bm.v0();
            e S = LaunchActivity.S();
            if (!PhotoViewer.r0().V0()) {
                if (S != null) {
                    if (!S.hasShownSheet()) {
                        g83Var = S.getResourceProvider();
                        iwbVar = g83Var;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) bm.V2(kh6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.append((CharSequence) bm.V2(kh6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', kh6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                        f0(v0, kh6.M0(2131748289, null), spannableStringBuilder, kh6.M0(2131748302, null), kh6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ff(i, max, iwbVar, glcVar, v0, arrayList, hashMap), iwbVar, true);
                        return true;
                    }
                } else {
                    iwbVar = null;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    spannableStringBuilder2.append((CharSequence) bm.V2(kh6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
                    spannableStringBuilder2.append((CharSequence) " ");
                    spannableStringBuilder2.append((CharSequence) bm.V2(kh6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', kh6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
                    f0(v0, kh6.M0(2131748289, null), spannableStringBuilder2, kh6.M0(2131748302, null), kh6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ff(i, max, iwbVar, glcVar, v0, arrayList, hashMap), iwbVar, true);
                    return true;
                }
            }
            g83Var = new g83();
            iwbVar = g83Var;
            SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
            spannableStringBuilder22.append((CharSequence) bm.V2(kh6.H(',', "MessageLockedStarsConfirmMessageMulti1", i7)));
            spannableStringBuilder22.append((CharSequence) " ");
            spannableStringBuilder22.append((CharSequence) bm.V2(kh6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', kh6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i7) * i2))));
            f0(v0, kh6.M0(2131748289, null), spannableStringBuilder22, kh6.M0(2131748302, null), kh6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ff(i, max, iwbVar, glcVar, v0, arrayList, hashMap), iwbVar, true);
            return true;
        }
        glcVar.a(hashMap);
        return false;
    }

    public static void a(qa9 qa9Var, int i, int i2, iwb iwbVar) {
        for (int i3 = 0; i3 < qa9Var.getChildCount(); i3++) {
            View childAt = qa9Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                lxb.O((RadioButton) childAt, i, i2, iwbVar);
                return;
            }
        }
        qa9Var.a(nwb.w0(i, iwbVar), nwb.w0(i2, iwbVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = xi7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = gi3.j(xi7.s1(i).P2(j));
        }
        if (M1 > 0 && M1 > xi7.s1(i).a4.getLong(js8.n(j, "ask_paid_message_", "_price"), 0L)) {
            return true;
        }
        return false;
    }

    public static void b(by7 by7Var, by7 by7Var2, by7 by7Var3) {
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
        by7Var3.setMaxValue(i7);
        by7Var3.setMinValue(i4);
        int value = by7Var3.getValue();
        if (value == i7) {
            i = i8;
        } else {
            i = 11;
        }
        by7Var2.setMaxValue(i);
        if (value == i4) {
            i2 = i5;
        } else {
            i2 = 0;
        }
        by7Var2.setMinValue(i2);
        int value2 = by7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i7 && value2 == i8) {
            actualMaximum = Math.min(i9, actualMaximum);
        }
        by7Var.setMaxValue(actualMaximum);
        if (value == i4 && value2 == i5) {
            i3 = i6;
        }
        by7Var.setMinValue(i3);
    }

    public static void b0(ck ckVar, de deVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            bm.w1(ckVar);
            String obj = ckVar.getText().toString();
            int i = nwb.a;
            mwb mwbVar = new mwb();
            File h = a.h();
            mwbVar.b = new File(h, "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            mwbVar.a = obj;
            nwb.g0 = nwb.a1(nwb.I.j0);
            mwbVar.F = njc.t0;
            nwb.x1(mwbVar, true, true, false);
            dv7.e().k(dv7.t4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), mwbVar);
            deVar.dismiss();
            SharedPreferences e1 = xi7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), kh6.M0(2131751668, null), 1).show();
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    public static long c(l61 l61Var, by7 by7Var, by7 by7Var2, by7 by7Var3, by7 by7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((by7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (by7Var2.getValue() - 120) % 12);
        by7Var.setMinValue(1);
        by7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = by7Var.getValue();
        int value3 = by7Var3.getValue();
        int value4 = by7Var4.getValue();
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
            l61Var.setText(kh6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    public static defpackage.de c0(final int r23, org.telegram.tgnet.TLRPC.TL_error r24, org.telegram.ui.ActionBar.e r25, org.telegram.tgnet.TLObject r26, java.lang.Object... r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):de");
    }

    public static void d(by7 by7Var, by7 by7Var2, by7 by7Var3) {
        int i;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = 1;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        by7Var3.setMinValue(i3);
        int value = by7Var3.getValue();
        if (value == i3) {
            i = i4;
        } else {
            i = 0;
        }
        by7Var2.setMinValue(i);
        int value2 = by7Var2.getValue();
        if (value == i3 && value2 == i4) {
            i2 = i5;
        }
        by7Var.setMinValue(i2);
    }

    public static void d0(Context context, iwb iwbVar, String str, TLRPC.WebPage webPage, final glc glcVar, b82 b82Var) {
        final View view;
        Activity X = bm.X(context);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        final de[] deVarArr = new de[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        String M0 = kh6.M0(2131746819, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131746820, null);
        final ?? editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = nwb.j5;
        lxb.X(editTextBoldCursor, i, iwbVar);
        lxb.D(editTextBoldCursor, nwb.Mi, iwbVar);
        editTextBoldCursor.setHint(kh6.M0(2131746818, null));
        editTextBoldCursor.setInputType(17);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setMaxLines(10);
        editTextBoldCursor.setSingleLine(false);
        editTextBoldCursor.setPadding(bm.M(16.0f), bm.M(13.0f), bm.M(16.0f), bm.M(13.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.B(nwb.q6, iwbVar);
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
                hj hjVar = hj.this;
                String trim = hjVar.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    matches = false;
                } else {
                    matches = dk.a.matcher(trim.trim()).matches();
                }
                if (!matches) {
                    bm.C3(hjVar);
                    return true;
                }
                glcVar.a(trim);
                de deVar2 = deVarArr[0];
                if (deVar2 != null) {
                    deVar2.dismiss();
                }
                View view2 = view;
                if (view2 != null) {
                    view2.requestFocus();
                }
                return true;
            }
        });
        ShapeDrawable b0 = nwb.b0(bm.M(22.0f), nwb.r1(0.06f, nwb.w0(i, iwbVar)));
        hxb K = lxb.K(0.06f, i);
        editTextBoldCursor.setBackground(b0);
        lxb.j(editTextBoldCursor, b0, K, null, iwbVar);
        LinearLayout j = op9.j(context, 1);
        j.addView((View) editTextBoldCursor, k1f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
        int i2 = g7d.f;
        if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
            g7d g7dVar = new g7d(context, iwbVar);
            g7dVar.setWebPage(webPage);
            j.addView(g7dVar, k1f.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
        }
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        deVar.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
        alertDialog$Builder.j(kh6.M0(2131751312, null), new o(editTextBoldCursor, glcVar, (byte) 8));
        alertDialog$Builder.g(kh6.M0(2131752563, null), new vg((byte) 7));
        if (b82Var != null) {
            alertDialog$Builder.h(kh6.M0(2131751556, null), new m0(b82Var, (byte) 14));
        }
        deVarArr[0] = deVar;
        deVar.k0 = false;
        deVar.setOnDismissListener(new o1(editTextBoldCursor, (byte) 2));
        deVarArr[0].setOnShowListener(new ch(editTextBoldCursor, (byte) 0));
        deVarArr[0].show();
        TextView textView = (TextView) deVarArr[0].d(-3);
        if (textView != null) {
            lxb.X(textView, nwb.q7, null);
        }
    }

    public static void e(TextView textView, by7 by7Var, fj fjVar, gj gjVar) {
        String str;
        String str2;
        int value = by7Var.getValue();
        int value2 = fjVar.getValue();
        int value3 = gjVar.getValue();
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
            str = kh6.G(i, "Days", new Object[0]);
        }
        if (i2 <= 0) {
            str2 = "";
        } else {
            str2 = kh6.G(i2, "Hours", new Object[0]);
        }
        if (i3 > 0) {
            str3 = kh6.G(i3, "Minutes", new Object[0]);
        }
        textView.setText(kh6.a0(null, null, 2131746840, kh6.a0(null, null, 2131746839, str, str2, str3).trim()));
    }

    public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
        if (tL_error != null && tL_error.code != 406 && tL_error.text != null && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = kh6.M0(2131689472, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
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
                    deVar.U = kh6.M0(2131748493, null);
                    break;
                case 1:
                    deVar.U = kh6.M0(2131746258, null);
                    break;
                case 2:
                    deVar.U = kh6.M0(2131751706, null);
                    break;
                case 3:
                case '\b':
                case '\r':
                    if (z) {
                        deVar.U = kh6.M0(2131752229, null);
                        break;
                    } else {
                        deVar.U = kh6.M0(2131749127, null);
                        break;
                    }
                case 4:
                    deVar.U = kh6.M0(2131743316, null);
                    break;
                case 5:
                    deVar.U = kh6.M0(2131747796, null);
                    alertDialog$Builder.g(kh6.M0(2131748066, null), new i6(eVar, (byte) 2));
                    break;
                case 6:
                    if (z) {
                        deVar.U = kh6.M0(2131752227, null);
                        break;
                    } else {
                        deVar.U = kh6.M0(2131749125, null);
                        break;
                    }
                case 7:
                case 11:
                    if (tLObject instanceof TLRPC.TL_channels_inviteToChannel) {
                        deVar.U = kh6.M0(2131754357, null);
                        break;
                    } else {
                        deVar.U = kh6.M0(2131754470, null);
                        break;
                    }
                case '\t':
                    deVar.U = kh6.M0(2131742333, null);
                    break;
                case '\n':
                    deVar.U = kh6.M0(2131754458, null);
                    break;
                case '\f':
                    if (z) {
                        deVar.U = kh6.M0(2131752230, null);
                        break;
                    } else {
                        deVar.U = kh6.M0(2131749128, null);
                        break;
                    }
                case 14:
                    if (z) {
                        deVar.U = kh6.M0(2131752228, null);
                        break;
                    } else {
                        deVar.U = kh6.M0(2131749126, null);
                        break;
                    }
                case 15:
                    deVar.S = kh6.M0(2131752241, null);
                    if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                        deVar.U = kh6.M0(2131752243, null);
                        break;
                    } else {
                        deVar.U = kh6.M0(2131752242, null);
                        break;
                    }
                case 16:
                    deVar.S = kh6.M0(2131752241, null);
                    deVar.U = kh6.M0(2131743345, null);
                    break;
                case 17:
                    if (z) {
                        deVar.U = kh6.M0(2131752226, null);
                        break;
                    } else {
                        deVar.U = kh6.M0(2131749124, null);
                        break;
                    }
                case 18:
                    deVar.U = kh6.M0(2131754469, null);
                    break;
                case 19:
                    if (z2) {
                        deVar.U = kh6.M0(2131748849, null);
                        break;
                    } else if (z) {
                        deVar.U = kh6.M0(2131748850, null);
                        break;
                    } else {
                        deVar.U = kh6.M0(2131748847, null);
                        break;
                    }
                case 20:
                    deVar.S = kh6.M0(2131742891, null);
                    deVar.U = kh6.M0(2131742961, null);
                    break;
                default:
                    deVar.U = kh6.M0(2131751063, null) + "\n" + tL_error.text;
                    break;
            }
            k10.u(null, 2131747497, alertDialog$Builder, null);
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
                    user = xi7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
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
                bm.g3(new md7(i, chat, arrayList, arrayList2, arrayList3, (byte) 1), 200L);
            }
        }
    }

    public static de f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, glc glcVar, iwb iwbVar, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int M;
        if (activity == null) {
            glcVar.a(Boolean.FALSE);
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, activity);
        ri2[] ri2VarArr = new ri2[1];
        boolean[] zArr = {false};
        ac acVar = new ac(activity, (byte) 10);
        dv7.i(acVar);
        lxb.X(acVar, nwb.j5, iwbVar);
        acVar.setTextSize(1, 16.0f);
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        acVar.setGravity(i | 48);
        acVar.setText(charSequence);
        mi miVar = new mi(activity, ri2VarArr, (byte) 1);
        de deVar = alertDialog$Builder.a;
        deVar.H = (byte) 6;
        alertDialog$Builder.n(miVar);
        TextView textView = new TextView(activity);
        bh4.w(textView, nwb.E8, iwbVar, 1, 20.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        if (kh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        miVar.addView(textView, k1f.d(-1, -2.0f, i3 | 48, 24.0f, 8.0f, 24.0f, 0.0f));
        if (kh6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        miVar.addView(acVar, k1f.d(-2, -2.0f, i4 | 48, 24.0f, 48.0f, 24.0f, 6.0f));
        if (!TextUtils.isEmpty(charSequence2)) {
            ri2 ri2Var = new ri2(1, iwbVar, activity);
            ri2VarArr[0] = ri2Var;
            int i7 = nwb.i6;
            pg0 f0 = nwb.f0(nwb.w0(i7, iwbVar), 7, bm.M(12.0f));
            hxb M2 = lxb.M(i7);
            ri2Var.setBackground(f0);
            lxb.j(ri2Var, f0, null, M2, iwbVar);
            ri2VarArr[0].setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ri2VarArr[0].getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            if (kh6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            layoutParams.gravity = i5 | 16;
            ri2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
            ri2VarArr[0].e(charSequence2, "", false, false, false);
            ri2 ri2Var2 = ri2VarArr[0];
            if (kh6.a0) {
                i6 = bm.M(4.0f);
            } else {
                i6 = 0;
            }
            int M3 = bm.M(12.0f);
            if (kh6.a0) {
                M = 0;
            } else {
                M = bm.M(4.0f);
            }
            ri2Var2.setPadding(i6, M3, M, bm.M(12.0f));
            miVar.addView(ri2VarArr[0], k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
            ri2VarArr[0].setOnClickListener(new xe(zArr, (byte) 0));
        }
        alertDialog$Builder.j(str2, new ye((byte) 0, glcVar, zArr));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        if (z) {
            deVar.V0 = true;
        }
        deVar.show();
        return deVar;
    }

    public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, by7 by7Var, by7 by7Var2, by7 by7Var3) {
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
        int value = by7Var.getValue();
        int value2 = by7Var2.getValue();
        int value3 = by7Var3.getValue();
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
        by7Var.setMinValue(0);
        int i15 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i15 > 0) {
            by7Var.setMaxValue(i3);
        }
        int value4 = by7Var.getValue();
        if (value4 == 0) {
            i6 = i13;
        } else {
            i6 = 0;
        }
        by7Var2.setMinValue(i6);
        if (i15 > 0) {
            if (value4 == i3) {
                i10 = i4;
            } else {
                i10 = 23;
            }
            by7Var2.setMaxValue(i10);
        }
        int value5 = by7Var2.getValue();
        if (value4 == 0 && value5 == i13) {
            i7 = i14;
        } else {
            i7 = 0;
        }
        by7Var3.setMinValue(i7);
        if (i15 > 0) {
            if (value4 == i3 && value5 == i4) {
                i9 = i12;
            } else {
                i9 = 59;
            }
            by7Var3.setMaxValue(i9);
        }
        int value6 = by7Var3.getValue();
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
            textView.setText(kh6.D0().w0((i * 3) + i8).format(timeInMillis2));
        }
        if (textView2 != null) {
            int i17 = (int) ((timeInMillis2 - j3) / 1000);
            if (i17 > 86400) {
                z2 = false;
                G = kh6.G(Math.round(i17 / 86400.0f), "DaysSchedule", new Object[0]);
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (i17 >= 3600) {
                    G = kh6.G(Math.round(i17 / 3600.0f), "HoursSchedule", new Object[0]);
                } else if (i17 >= 60) {
                    G = kh6.G(Math.round(i17 / 60.0f), "MinutesSchedule", new Object[0]);
                } else {
                    G = kh6.G(i17, "SecondsSchedule", new Object[0]);
                }
            }
            if (textView2.getTag() != null) {
                z = true;
                Object[] objArr = new Object[1];
                objArr[z2 ? 1 : 0] = G;
                textView2.setText(kh6.a0("VoipChannelScheduleInfo", null, 2131743048, objArr));
            } else {
                z = true;
                Object[] objArr2 = new Object[1];
                objArr2[z2 ? 1 : 0] = G;
                textView2.setText(kh6.a0("VoipGroupScheduleInfo", null, 2131742927, objArr2));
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

    public static void g0(org.telegram.ui.ActionBar.e r29, long r30, final org.telegram.tgnet.TLRPC.User r32, final org.telegram.tgnet.TLRPC.Chat r33, final org.telegram.tgnet.TLRPC.EncryptedChat r34, final boolean r35, org.telegram.tgnet.TLRPC.ChatFull r36, final defpackage.fl7 r37, defpackage.iwb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk.g0(org.telegram.ui.ActionBar.e, long, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, boolean, org.telegram.tgnet.TLRPC$ChatFull, fl7, iwb):void");
    }

    public static boolean h(Context context, int i, long j, boolean z) {
        TLRPC.Chat M0;
        if (gi3.y(j) && (M0 = xi7.s1(i).M0(Long.valueOf(-j))) != null && M0.slowmode_enabled && !we2.N(M0)) {
            if (!z) {
                TLRPC.ChatFull N0 = xi7.s1(i).N0(M0.id);
                if (N0 == null) {
                    N0 = ml7.a0(i).F0(M0.id, we2.T(M0), new CountDownLatch(1), false, false, 0);
                }
                if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                    z = true;
                }
            }
            if (z) {
                K(context, M0.title, kh6.M0(2131744966, null)).o();
                return true;
            }
            return false;
        }
        return false;
    }

    public static void h0(kw1 kw1Var, pa7 pa7Var, long j, iwb iwbVar, sn1 sn1Var) {
        TLRPC.User user;
        TLRPC.Chat chat;
        int M;
        int M2;
        if (kw1Var.getParentActivity() != null && pa7Var != null) {
            k5 accountInstance = kw1Var.getAccountInstance();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i > 0) {
                user = xi7.s1(accountInstance.a).X1(Long.valueOf(j));
            } else {
                user = null;
            }
            if (i < 0) {
                chat = xi7.s1(accountInstance.a).M0(Long.valueOf(-j));
            } else {
                chat = null;
            }
            if (user != null || chat != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, kw1Var.getParentActivity());
                de deVar = alertDialog$Builder.a;
                deVar.N0 = false;
                deVar.O = new o1(sn1Var, (byte) 3);
                deVar.S = kh6.M0(2131753677, null);
                if (user != null) {
                    deVar.U = bm.V2(kh6.a0("BlockUserReplyAlert", null, 2131753671, bkc.k(user, true)));
                } else {
                    deVar.U = bm.V2(kh6.a0("BlockUserReplyAlert", null, 2131753671, chat.title));
                }
                LinearLayout linearLayout = new LinearLayout(kw1Var.getParentActivity());
                linearLayout.setOrientation(1);
                ri2[] ri2VarArr = {new ri2(1, iwbVar, kw1Var.getParentActivity())};
                ri2VarArr[0].setBackgroundDrawable(nwb.M0(false));
                ri2VarArr[0].setTag(0);
                ri2VarArr[0].e(kh6.M0(2131751460, null), "", true, false, false);
                ri2 ri2Var = ri2VarArr[0];
                if (kh6.a0) {
                    M = bm.M(16.0f);
                } else {
                    M = bm.M(8.0f);
                }
                if (kh6.a0) {
                    M2 = bm.M(8.0f);
                } else {
                    M2 = bm.M(16.0f);
                }
                ri2Var.setPadding(M, 0, M2, 0);
                linearLayout.addView(ri2VarArr[0], k1f.o(-1, -2));
                ri2VarArr[0].setOnClickListener(new df(ri2VarArr, (byte) 1));
                alertDialog$Builder.n(linearLayout);
                alertDialog$Builder.j(kh6.M0(2131753680, null), new ei(user, accountInstance, kw1Var, chat, pa7Var, ri2VarArr, iwbVar));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                kw1Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    lxb.X(textView, nwb.q7, null);
                }
            }
        }
    }

    public static de i(Activity activity, zj zjVar) {
        if (njc.c() < 2) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        de deVar = alertDialog$Builder.a;
        fd fdVar = deVar.J0;
        de[] deVarArr = new de[1];
        LinearLayout l = lu2.l(activity, 1);
        for (int i = 0; i < 4; i++) {
            if (njc.h(i).f() != null) {
                l5 l5Var = new l5(activity, false);
                l5Var.f = i;
                TLRPC.User f = njc.h(i).f();
                zc0 zc0Var = l5Var.e;
                zc0Var.q(f);
                l5Var.a.l(sx2.m(0, f.first_name, f.last_name), false);
                lf0 lf0Var = l5Var.c;
                lf0Var.getImageReceiver().d = i;
                lf0Var.g(f, zc0Var);
                l5Var.d.setVisibility(4);
                l5Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
                l5Var.setBackgroundDrawable(nwb.M0(false));
                l.addView(l5Var, k1f.o(-1, 50));
                l5Var.setOnClickListener(new c0(deVarArr, fdVar, zjVar, (byte) 4));
            }
        }
        deVar.S = kh6.M0(2131745335, null);
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(kh6.M0(2131752563, null), null);
        deVarArr[0] = deVar;
        return deVar;
    }

    public static void i0(Context context, int i, long j) {
        vy0 h = op9.h(1, null, context, false);
        LinearLayout j2 = op9.j(context, 1);
        j2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, k1f.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232800);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, k1f.e(-1, -1, 17));
        int M = bm.M(80.0f);
        int i2 = nwb.Di;
        ShapeDrawable K = nwb.K(M, nwb.x0(null, i2, false));
        hxb M2 = lxb.M(i2);
        frameLayout2.setBackground(K);
        lxb.j(frameLayout2, K, M2, null, null);
        frameLayout.addView(frameLayout2, k1f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        int i3 = nwb.G6;
        bh4.w(textView, i3, null, 1, 20.0f);
        textView.setText(kh6.M0(2131752598, null));
        textView.setGravity(17);
        TextView m = js8.m(j2, textView, k1f.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
        lxb.X(m, i3, null);
        m.setTextSize(1, 14.0f);
        op9.r(null, null, 2131752599, new Object[]{gi3.k(i, j)}, m);
        m.setGravity(17);
        j2.addView(m, k1f.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
        l61 l61Var = new l61(null, context, true);
        l61Var.i(kh6.M0(2131752600, null), false, true);
        j2.addView(l61Var, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
        h.N = j2;
        l61Var.setOnClickListener(new di(i, l61Var, h, j));
        h.G();
        h.show();
    }

    public static de j(Context context, iwb iwbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        String M0 = kh6.M0(2131754228, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        int i = nwb.L5;
        alertDialog$Builder.l(2131624119, 72, nwb.x0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(kh6.M0(2131746966, null), new kh(context, (byte) 0));
        alertDialog$Builder.g(kh6.M0(2131751730, null), null);
        return deVar;
    }

    public static void j0(String str, e eVar) {
        String G;
        if (str != null && str.startsWith("FLOOD_WAIT") && eVar != null && eVar.getParentActivity() != null) {
            int intValue = Utilities.z(str).intValue();
            if (intValue < 60) {
                G = kh6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = kh6.G(intValue / 60, "Minutes", new Object[0]);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            String M0 = kh6.M0(2131689472, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.a0("FloodWaitTime", null, 2131750639, G);
            alertDialog$Builder.j(kh6.M0(2131747497, null), null);
            eVar.showDialog(deVar, true, null);
        }
    }

    public static void k(Context context, iwb iwbVar, bk bkVar) {
        int x0;
        int x02;
        int x03;
        int x04;
        int x05;
        if (context == null) {
            return;
        }
        int i = nwb.j5;
        if (iwbVar != null) {
            x0 = iwbVar.g(i);
            x02 = iwbVar.g(nwb.h5);
            iwbVar.g(nwb.yj);
            iwbVar.g(nwb.Cj);
            iwbVar.g(nwb.E8);
            iwbVar.g(nwb.G8);
            iwbVar.g(nwb.i6);
            x03 = iwbVar.g(nwb.Hi);
            x04 = iwbVar.g(nwb.Di);
            x05 = iwbVar.g(nwb.Fi);
        } else {
            x0 = nwb.x0(null, i, false);
            x02 = nwb.x0(null, nwb.h5, false);
            nwb.x0(null, nwb.yj, false);
            nwb.x0(null, nwb.Cj, false);
            nwb.x0(null, nwb.E8, false);
            nwb.x0(null, nwb.G8, false);
            nwb.x0(null, nwb.i6, false);
            x03 = nwb.x0(null, nwb.Hi, false);
            x04 = nwb.x0(null, nwb.Di, false);
            x05 = nwb.x0(null, nwb.Fi, false);
        }
        int i2 = x04;
        int i3 = x05;
        int i4 = x02;
        int i5 = x03;
        oo6 oo6Var = new oo6(context, iwbVar);
        ((vy0) oo6Var.a).u0 = false;
        int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        kj kjVar = new kj(context, iwbVar, iArr);
        kjVar.setMinValue(0);
        kjVar.setMaxValue(16);
        kjVar.setTextColor(x0);
        kjVar.setValue(0);
        kjVar.setFormatter(new jh(iArr, (byte) 0));
        lj ljVar = new lj(context, kjVar, (byte) 0);
        ljVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ljVar.addView(frameLayout, k1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131753862, null));
        textView.setTextColor(x0);
        lu2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, k1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        ljVar.addView(linearLayout, k1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        mj mjVar = new mj(context, true, true, false, (byte) 0);
        linearLayout.addView(kjVar, k1f.l(1.0f, 0, 270));
        mjVar.setPadding(0, 0, 0, 0);
        mjVar.setGravity(17);
        mjVar.setTextColor(i5);
        mjVar.setTextSize(bm.M(14.0f));
        mjVar.setTypeface(bm.o());
        int M = bm.M(8.0f);
        mjVar.setBackgroundDrawable(nwb.i0(M, M, M, M, i2, i3, i3));
        ljVar.addView(mjVar, k1f.t(-1, 48, 83, 16, 15, 16, 16));
        mjVar.setText(kh6.M0(2131751392, null));
        kjVar.setOnValueChangedListener(new m0(mjVar, (byte) 15));
        mjVar.setOnClickListener(new wg(iArr, kjVar, bkVar, oo6Var, (byte) 1));
        vy0 vy0Var = (vy0) oo6Var.a;
        vy0Var.N = ljVar;
        vy0Var.show();
        vy0Var.o0(i4);
        vy0Var.H(i4);
    }

    public static void k0(Context context, iwb iwbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
        TLObject b2 = xi7.s1(i).b2(j);
        LinearLayout j2 = op9.j(context, 1);
        j2.addView(new h2b(context, starGift, b2), k1f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(context);
        lxb.X(textView, nwb.j5, iwbVar);
        textView.setTextSize(1, 16.0f);
        op9.r(null, null, 2131749349, new Object[]{gi3.G(null, null, b2)}, textView);
        j2.addView(textView, k1f.t(-1, -2, 48, 24, 0, 24, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        alertDialog$Builder.n(j2);
        alertDialog$Builder.j(kh6.M0(2131749350, null), new oe(runnable, (byte) 1));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.o();
    }

    public static oo6 l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, glc glcVar, Runnable runnable, boolean z, boolean z2, iwb iwbVar) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        oo6 oo6Var = new oo6(context, iwbVar);
        ((vy0) oo6Var.a).u0 = false;
        by7 by7Var = new by7(context, iwbVar);
        by7Var.setTextOffset(bm.M(10.0f));
        by7Var.setItemCount(5);
        by7 by7Var2 = new by7(context, iwbVar);
        by7Var2.setItemCount(5);
        by7Var2.setTextOffset(-bm.M(10.0f));
        by7 by7Var3 = new by7(context, iwbVar);
        by7Var3.setItemCount(5);
        by7Var3.setTextOffset(-bm.M(24.0f));
        cj cjVar = new cj(context, by7Var, by7Var2, by7Var3);
        cjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        cjVar.addView(frameLayout, k1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        bh4.w(textView, nwb.j5, iwbVar, 1, 20.0f);
        frameLayout.addView(textView, k1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        cjVar.addView(linearLayout, k1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        int i3 = calendar.get(1) - 149;
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i4 = calendar.get(5);
        int i5 = calendar.get(2);
        int i6 = calendar.get(1);
        int i7 = i6 + 1;
        se seVar = new se(by7Var3, i7, by7Var, by7Var2, i6, i5, i4);
        System.currentTimeMillis();
        TextView textView2 = new TextView(context);
        linearLayout.addView(by7Var, k1f.l(0.25f, 0, 270));
        by7Var.setMinValue(1);
        by7Var.setMaxValue(31);
        by7Var.setWrapSelectorWheel(false);
        by7Var.setFormatter(new e((byte) 16));
        m0 m0Var = new m0(seVar, (byte) 9);
        by7Var.setOnScrollListener(m0Var);
        by7Var2.setMinValue(0);
        by7Var2.setMaxValue(11);
        by7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(by7Var2, k1f.l(0.5f, 0, 270));
        by7Var2.setFormatter(new e((byte) 17));
        by7Var2.setOnScrollListener(m0Var);
        by7Var3.setMinValue(i3);
        by7Var3.setMaxValue(i7);
        by7Var3.setWrapSelectorWheel(false);
        by7Var3.setFormatter(new te(i7, (byte) 0));
        linearLayout.addView(by7Var3, k1f.l(0.25f, 0, 270));
        by7Var3.setOnScrollListener(m0Var);
        if (tL_birthday != null) {
            by7Var.setValue(tL_birthday.day);
            by7Var2.setValue(tL_birthday.month - 1);
            if ((tL_birthday.flags & 1) != 0) {
                by7Var3.setValue(tL_birthday.year);
            } else {
                by7Var3.setValue(i7);
            }
        } else {
            by7Var.setValue(calendar.get(5));
            by7Var2.setValue(calendar.get(2));
            by7Var3.setValue(i7);
        }
        seVar.run();
        if (runnable != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            ic6 ic6Var = new ic6(context, null);
            ic6Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
            ic6Var.setTextSize(1, 13.0f);
            lxb.X(ic6Var, nwb.q5, iwbVar);
            lxb.G(ic6Var, nwb.Xc, iwbVar);
            ic6Var.setGravity(17);
            frameLayout2.addView(ic6Var, k1f.e(-2, -2, 17));
            cjVar.addView(frameLayout2, k1f.o(-1, -2));
            int i8 = njc.t0;
            be beVar = new be(i8, ic6Var, (byte) 1);
            beVar.run();
            dv7.f(i8).h(frameLayout2, dv7.m0, new sg2(beVar, (byte) 3));
            sx2.r(i8).D(false);
        }
        if (z) {
            l61 l61Var = new l61(iwbVar, context, false);
            l61Var.i(kh6.M0(2131751628, null), false, true);
            l61Var.setOnClickListener(new ue(by7Var3, i7, seVar, (byte) 0));
            cjVar.addView(l61Var, k1f.t(-1, 48, 83, 16, 15, 16, 4));
        }
        textView2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        textView2.setGravity(17);
        lxb.X(textView2, nwb.Hi, iwbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(str2);
        int M = bm.M(24.0f);
        int i9 = nwb.Di;
        int w0 = nwb.w0(i9, iwbVar);
        int i10 = nwb.Fi;
        int w02 = nwb.w0(i10, iwbVar);
        pg0 i0 = nwb.i0(M, M, M, M, w0, w02, w02);
        hxb M2 = lxb.M(i9);
        hxb M3 = lxb.M(i10);
        textView2.setBackground(i0);
        lxb.j(textView2, i0, M2, M3, iwbVar);
        w7f.b(textView2, 0.02f, 1.2f);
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
        cjVar.addView(textView2, k1f.t(-1, 48, 83, 16, i, 16, i2));
        textView2.setOnClickListener(new ve(by7Var, by7Var2, by7Var3, i7, oo6Var, glcVar));
        if (z2) {
            l61 l61Var2 = new l61(iwbVar, context, false);
            l61Var2.i(kh6.M0(2131753700, null), false, true);
            l61Var2.f();
            l61Var2.setOnClickListener(new t(oo6Var, glcVar, (byte) 12));
            cjVar.addView(l61Var2, k1f.t(-1, 48, 83, 16, 4, 16, 16));
        }
        ((vy0) oo6Var.a).N = cjVar;
        return oo6Var;
    }

    public static void l0(Context context, iwb iwbVar, String str, boolean z, final zkc zkcVar) {
        int i;
        if (!bm.F1(context)) {
            return;
        }
        final de[] deVarArr = new de[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        String M0 = kh6.M0(2131747445, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(1, 14.0f);
        int i2 = nwb.j5;
        lxb.X(textView, i2, iwbVar);
        textView.setGravity(17);
        textView.setMaxLines(5);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(bm.M(14.0f), bm.M(12.0f), bm.M(14.0f), bm.M(12.0f));
        ShapeDrawable b0 = nwb.b0(bm.M(22.0f), nwb.r1(0.06f, nwb.w0(i2, iwbVar)));
        hxb K = lxb.K(0.06f, i2);
        textView.setBackground(b0);
        lxb.j(textView, b0, K, null, iwbVar);
        final ri2 ri2Var = new ri2(1, iwbVar, context);
        ri2Var.setMultiline(true);
        ri2Var.getTextView().getLayoutParams().width = -1;
        ri2Var.getTextView().setSingleLine(false);
        ri2Var.getTextView().setMaxLines(3);
        ri2Var.getTextView().setTextSize(1, 16.0f);
        if (z) {
            i = 2131752851;
        } else {
            i = 2131752850;
        }
        ri2Var.e(kh6.M0(i, null), "", false, false, false);
        ri2Var.setOnClickListener(new le(ri2Var, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(textView, k1f.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
        linearLayout.addView(ri2Var, k1f.t(-1, -2, 3, 8, 6, 8, 4));
        alertDialog$Builder.n(linearLayout);
        deVar.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
        alertDialog$Builder.j(kh6.M0(2131747483, null), new vd() {
            @Override
            public final void m(de deVar2, int i3) {
                byte b = r4;
                de[] deVarArr2 = deVarArr;
                ri2 ri2Var2 = ri2Var;
                zkc zkcVar2 = zkcVar;
                switch (b) {
                    case 0:
                        zkcVar2.a(Boolean.TRUE, Boolean.valueOf(ri2Var2.b()));
                        de deVar3 = deVarArr2[0];
                        if (deVar3 != null) {
                            deVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        zkcVar2.a(Boolean.FALSE, Boolean.valueOf(ri2Var2.b()));
                        de deVar4 = deVarArr2[0];
                        if (deVar4 != null) {
                            deVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        alertDialog$Builder.g(kh6.M0(2131752563, null), new vd() {
            @Override
            public final void m(de deVar2, int i3) {
                byte b = r4;
                de[] deVarArr2 = deVarArr;
                ri2 ri2Var2 = ri2Var;
                zkc zkcVar2 = zkcVar;
                switch (b) {
                    case 0:
                        zkcVar2.a(Boolean.TRUE, Boolean.valueOf(ri2Var2.b()));
                        de deVar3 = deVarArr2[0];
                        if (deVar3 != null) {
                            deVar3.dismiss();
                            return;
                        }
                        return;
                    default:
                        zkcVar2.a(Boolean.FALSE, Boolean.valueOf(ri2Var2.b()));
                        de deVar4 = deVarArr2[0];
                        if (deVar4 != null) {
                            deVar4.dismiss();
                            return;
                        }
                        return;
                }
            }
        });
        deVarArr[0] = alertDialog$Builder.o();
    }

    public static void m(org.telegram.ui.ActionBar.e r30, java.util.concurrent.atomic.AtomicBoolean r31, org.telegram.tgnet.TLRPC.User r32, java.lang.Runnable r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk.m(org.telegram.ui.ActionBar.e, java.util.concurrent.atomic.AtomicBoolean, org.telegram.tgnet.TLRPC$User, java.lang.Runnable):void");
    }

    public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, u11 u11Var, TLRPC.WebPage webPage, iwb iwbVar) {
        String scheme;
        boolean z5;
        boolean z6;
        if (!bm.F1(context)) {
            return;
        }
        if (str == null) {
            scheme = null;
        } else {
            scheme = Uri.parse(str).getScheme();
        }
        if (!v11.h(str) && z3 && !"mailto".equalsIgnoreCase(scheme)) {
            String d = v11.d(str, z);
            qg2 qg2Var = new qg2(context, str, j, z2, u11Var);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
            String M0 = kh6.M0(2131747445, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            TextView textView = new TextView(context);
            textView.setText(d);
            textView.setTextSize(1, 14.0f);
            int i = nwb.j5;
            lxb.X(textView, i, iwbVar);
            textView.setGravity(17);
            textView.setMaxLines(5);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(bm.M(14.0f), bm.M(12.0f), bm.M(14.0f), bm.M(12.0f));
            ShapeDrawable b0 = nwb.b0(bm.M(22.0f), nwb.r1(0.06f, nwb.w0(i, iwbVar)));
            hxb K = lxb.K(0.06f, i);
            textView.setBackground(b0);
            lxb.j(textView, b0, K, null, iwbVar);
            LinearLayout j2 = op9.j(context, 1);
            j2.addView(textView, k1f.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
            int i2 = g7d.f;
            if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                g7d g7dVar = new g7d(context, iwbVar);
                g7dVar.setWebPage(webPage);
                j2.addView(g7dVar, k1f.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
            }
            alertDialog$Builder.n(j2);
            deVar.a = Math.min(bm.M(320.0f), (bm.q.x * 85) / 100);
            alertDialog$Builder.j(kh6.M0(2131747483, null), new m0(qg2Var, (byte) 16));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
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
        ic6 ic6Var = new ic6(context, null);
        dv7.i(ic6Var);
        lxb.X(ic6Var, nwb.j5, null);
        lxb.G(ic6Var, nwb.Xc, null);
        ic6Var.setTextSize(1, 16.0f);
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ic6Var.setGravity(i | 48);
        FrameLayout frameLayout = new FrameLayout(context);
        de deVar = alertDialog$Builder.a;
        deVar.H = (byte) 6;
        alertDialog$Builder.n(frameLayout);
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.s(bm.M(18.0f));
        lf0 lf0Var = new lf0(context);
        lf0Var.setRoundRadius(bm.M(20.0f));
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(lf0Var, k1f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        qua quaVar = new qua(context);
        lxb.W(quaVar, nwb.E8, null);
        quaVar.setTextSize(20);
        quaVar.setTypeface(bm.o());
        if (kh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        quaVar.setGravity(i3 | 16);
        quaVar.setEllipsizeByGradient(true);
        quaVar.l(user.first_name, false);
        if (user.scam) {
            quaVar.i(nwb.f1);
        } else if (user.fake) {
            quaVar.i(nwb.g1);
        } else if (user.verified) {
            Drawable e = k10.e(context, 2131232826);
            int i11 = nwb.z9;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            lxb.x(quaVar, e, i11, null, mode);
            Drawable e2 = k10.e(context, 2131232827);
            lxb.x(quaVar, e2, nwb.A9, null, mode);
            quaVar.i(new zo2(e, e2));
        }
        TextView textView = new TextView(context);
        lxb.X(textView, nwb.m5, null);
        js8.w(textView, 1, 14.0f, 1, 1);
        textView.setSingleLine(true);
        if (kh6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setOnClickListener(new ne(user, eVar, alertDialog$Builder, (byte) 0));
        SpannableString valueOf = SpannableString.valueOf(kh6.M0(2131748070, null).concat("  "));
        wo2 wo2Var = new wo2(2131230878, 0);
        wo2Var.n = 1;
        wo2Var.c(bm.M(10.0f));
        valueOf.setSpan(wo2Var, valueOf.length() - 1, valueOf.length(), 33);
        textView.setText(valueOf);
        boolean z = kh6.a0;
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
        frameLayout.addView(quaVar, k1f.d(-1, -2.0f, i12, f, 0.0f, i7, 0.0f));
        boolean z2 = kh6.a0;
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
        frameLayout.addView(textView, k1f.d(-1, -2.0f, i14, f2, 24.0f, i13, 0.0f));
        if (kh6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        frameLayout.addView(ic6Var, k1f.d(-2, -2.0f, i10 | 48, 24.0f, 57.0f, 24.0f, 1.0f));
        if (bkc.B(user)) {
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
        alertDialog$Builder.j(kh6.M0(2131744505, r5), new oe(runnable, (byte) 0));
        alertDialog$Builder.g(kh6.M0(2131752563, r5), r5);
        eVar.showDialog(deVar, false, new pe(runnable2, (byte) 0));
        ic6Var.setText(bm.Q2(kh6.M0(2131752870, r5), -1, 0, new qe(deVar, context, (byte) 0), r5));
    }

    public static void n0(e eVar, String str, boolean z, boolean z2) {
        o0(eVar, str, z, true, z2, false, null, null, null);
    }

    public static oo6 o(Activity activity, fl7 fl7Var, iwb iwbVar) {
        if (activity == null) {
            return null;
        }
        oo6 oo6Var = new oo6(activity, iwbVar);
        ((vy0) oo6Var.a).u0 = false;
        by7 by7Var = new by7(activity, iwbVar);
        by7Var.setTextOffset(bm.M(10.0f));
        by7Var.setItemCount(5);
        by7 by7Var2 = new by7(activity, iwbVar);
        by7Var2.setItemCount(5);
        by7Var2.setTextOffset(-bm.M(10.0f));
        by7 by7Var3 = new by7(activity, iwbVar);
        by7Var3.setItemCount(5);
        by7Var3.setTextOffset(-bm.M(24.0f));
        ui uiVar = new ui(activity, by7Var, by7Var2, by7Var3, (byte) 6);
        uiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        uiVar.addView(frameLayout, k1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(activity);
        textView.setText(kh6.M0(2131752090, null));
        bh4.w(textView, nwb.j5, iwbVar, 1, 20.0f);
        frameLayout.addView(textView, k1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 10));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        uiVar.addView(linearLayout, k1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        System.currentTimeMillis();
        ac acVar = new ac(activity, (byte) 7);
        linearLayout.addView(by7Var, k1f.l(0.25f, 0, 270));
        by7Var.setMinValue(1);
        by7Var.setMaxValue(31);
        by7Var.setWrapSelectorWheel(false);
        by7Var.setFormatter(new vg((byte) 11));
        lg lgVar = new lg(by7Var, by7Var2, by7Var3, (byte) 2);
        by7Var.setOnValueChangedListener(lgVar);
        by7Var2.setMinValue(0);
        by7Var2.setMaxValue(11);
        by7Var2.setWrapSelectorWheel(false);
        linearLayout.addView(by7Var2, k1f.l(0.5f, 0, 270));
        by7Var2.setFormatter(new vg((byte) 12));
        by7Var2.setOnValueChangedListener(lgVar);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = calendar.get(1);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i2 = calendar.get(1);
        by7Var3.setMinValue(i);
        by7Var3.setMaxValue(i2);
        by7Var3.setWrapSelectorWheel(false);
        by7Var3.setFormatter(new vg((byte) 13));
        linearLayout.addView(by7Var3, k1f.l(0.25f, 0, 270));
        by7Var3.setOnValueChangedListener(lgVar);
        by7Var.setValue(31);
        by7Var2.setValue(12);
        by7Var3.setValue(i2);
        b(by7Var, by7Var2, by7Var3);
        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        acVar.setGravity(17);
        lxb.X(acVar, nwb.Hi, iwbVar);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(bm.o());
        acVar.setText(kh6.M0(2131748803, null));
        int M = bm.M(8.0f);
        int i3 = nwb.Di;
        int w0 = nwb.w0(i3, iwbVar);
        int i4 = nwb.Fi;
        int w02 = nwb.w0(i4, iwbVar);
        pg0 i0 = nwb.i0(M, M, M, M, w0, w02, w02);
        hxb M2 = lxb.M(i3);
        hxb M3 = lxb.M(i4);
        acVar.setBackground(i0);
        lxb.j(acVar, i0, M2, M3, iwbVar);
        uiVar.addView(acVar, k1f.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new rg(by7Var, by7Var2, by7Var3, calendar, fl7Var, oo6Var, (byte) 2));
        ((vy0) oo6Var.a).N = uiVar;
        return oo6Var;
    }

    public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, u11 u11Var, TLRPC.WebPage webPage, iwb iwbVar) {
        long j;
        if (eVar != null && eVar.getParentActivity() != null) {
            if (eVar instanceof kw1) {
                j = ((kw1) eVar).y8;
            } else {
                j = 0;
            }
            m0(eVar.getParentActivity(), str, z, z2, z3, z4, j, u11Var, webPage, iwbVar);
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
        if (eVar.getParentActivity() != null && user != null && !bkc.z(user) && njc.h(eVar.getCurrentAccount()).e() != user.id) {
            eVar.getCurrentAccount();
            Activity parentActivity = eVar.getParentActivity();
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            if (z) {
                M0 = kh6.M0(2131743197, null);
                a0 = kh6.a0("VideoCallAlert", null, 2131743198, bkc.r(user));
            } else {
                M0 = kh6.M0(2131752605, null);
                a0 = kh6.a0("CallAlert", null, 2131752606, bkc.r(user));
            }
            TextView textView = new TextView(parentActivity);
            dv7.i(textView);
            lxb.X(textView, nwb.j5, null);
            textView.setTextSize(1, 16.0f);
            int i6 = 3;
            if (kh6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(bm.V2(a0));
            zc0 zc0Var = new zc0((iwb) null);
            zc0Var.s(bm.M(12.0f));
            zc0Var.p = 1.0f;
            eVar.getCurrentAccount();
            zc0Var.q(user);
            lf0 lf0Var = new lf0(parentActivity);
            lf0Var.setRoundRadius(bm.M(20.0f));
            lf0Var.g(user, zc0Var);
            if (kh6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            frameLayout.addView(lf0Var, k1f.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
            TextView textView2 = new TextView(parentActivity);
            bh4.w(textView2, nwb.E8, null, 1, 20.0f);
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            if (kh6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(M0);
            boolean z2 = kh6.a0;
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
            frameLayout.addView(textView2, k1f.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
            if (kh6.a0) {
                i6 = 5;
            }
            frameLayout.addView(textView, k1f.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(kh6.M0(2131752608, null), new vh(eVar, user, z, (byte) 0));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            eVar.showDialog(alertDialog$Builder.a);
        }
    }

    public static void p0(Activity activity, int i, Runnable runnable, boolean z, iwb iwbVar) {
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = xi7.s1(i).i3;
        if ((i2 & 1) != 0) {
            k10.s(null, 2131748421, arrayList, 0, arrayList2);
        }
        if ((i2 & 2) != 0) {
            k10.s(null, 2131748423, arrayList, 1, arrayList2);
        }
        if ((i2 & 4) != 0) {
            k10.s(null, 2131748419, arrayList, 3, arrayList2);
        }
        arrayList.add(kh6.M0(2131748422, null));
        arrayList2.add(2);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, activity);
        alertDialog$Builder.a.S = kh6.M0(2131748420, null);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            qa9 qa9Var = new qa9(activity, iwbVar);
            qa9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            qa9Var.setTag(Integer.valueOf(i3));
            a(qa9Var, nwb.g7, nwb.E5, null);
            CharSequence charSequence = (CharSequence) arrayList.get(i3);
            if (bna.k0 == ((Integer) arrayList2.get(i3)).intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            qa9Var.b(charSequence, z2);
            int i4 = nwb.i6;
            pg0 f0 = nwb.f0(nwb.x0(null, i4, false), 2, -1);
            hxb M = lxb.M(i4);
            qa9Var.setBackground(f0);
            lxb.j(qa9Var, f0, null, M, null);
            linearLayout.addView(qa9Var);
            qa9Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, (byte) 2));
        }
        if (!z) {
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        }
        de o = alertDialog$Builder.o();
        if (z) {
            o.setCanceledOnTouchOutside(false);
        }
    }

    public static void q(org.telegram.ui.ActionBar.e r32, int r33, org.telegram.tgnet.TLRPC.User r34, org.telegram.tgnet.TLRPC.Chat r35, boolean r36, defpackage.dl7 r37, defpackage.iwb r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk.q(org.telegram.ui.ActionBar.e, int, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, boolean, dl7, iwb):void");
    }

    public static void q0(int i, iwb iwbVar, e eVar) {
        if (i != 0 && eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, eVar.getParentActivity());
            String M0 = kh6.M0(2131743504, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (i == 1) {
                deVar.U = kh6.M0(2131751045, null);
            } else if (i == 2) {
                deVar.U = kh6.M0(2131751057, null);
            } else if (i == 3) {
                deVar.U = kh6.M0(2131751051, null);
            } else if (i == 4) {
                deVar.U = kh6.M0(2131751044, null);
            } else if (i == 5) {
                deVar.U = kh6.M0(2131751056, null);
            } else if (i == 6) {
                deVar.U = kh6.M0(2131751050, null);
            } else if (i == 7) {
                deVar.U = kh6.M0(2131751048, null);
            } else if (i == 8) {
                deVar.U = kh6.M0(2131751049, null);
            } else if (i == 9) {
                deVar.U = kh6.M0(2131751040, null);
            } else if (i == 10) {
                deVar.U = kh6.M0(2131751052, null);
            } else if (i == 11) {
                deVar.U = kh6.M0(2131751041, null);
            } else if (i == 12) {
                deVar.U = kh6.M0(2131751053, null);
            } else if (i == 13) {
                deVar.U = kh6.M0(2131751038, null);
            } else if (i == 14) {
                deVar.U = kh6.M0(2131751039, null);
            } else if (i == 15) {
                deVar.U = kh6.M0(2131751046, null);
            } else if (i == 16) {
                deVar.U = kh6.M0(2131751047, null);
            } else if (i == 17) {
                deVar.U = kh6.M0(2131751058, null);
            } else if (i == 18) {
                deVar.U = kh6.M0(2131751059, null);
            } else if (i == 19) {
                deVar.U = kh6.M0(2131751054, null);
            } else if (i == 20) {
                deVar.U = kh6.M0(2131751055, null);
            } else if (i == 21) {
                deVar.U = kh6.M0(2131751042, null);
            } else if (i == 22) {
                deVar.U = kh6.M0(2131751043, null);
            }
            alertDialog$Builder.j(kh6.M0(2131747497, null), null);
            eVar.showDialog(deVar, true, null);
        }
    }

    public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, dl7 dl7Var) {
        iwb iwbVar;
        if (eVar != null) {
            iwbVar = eVar.getResourceProvider();
        } else {
            iwbVar = null;
        }
        s(eVar, z, false, chat, user, z2, z3, z4, z5, dl7Var, iwbVar);
    }

    public static de r0(e eVar, String str, String str2, iwb iwbVar) {
        if (eVar == null) {
            eVar = LaunchActivity.S();
        }
        if (str2 != null && eVar != null && eVar.getParentActivity() != null) {
            de deVar = L(eVar.getParentActivity(), str, str2, null, null, iwbVar).a;
            eVar.showDialog(deVar);
            return deVar;
        }
        return null;
    }

    public static void s(final org.telegram.ui.ActionBar.e r44, final boolean r45, final boolean r46, final org.telegram.tgnet.TLRPC.Chat r47, final org.telegram.tgnet.TLRPC.User r48, final boolean r49, final boolean r50, boolean r51, final boolean r52, final defpackage.dl7 r53, final defpackage.iwb r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk.s(org.telegram.ui.ActionBar.e, boolean, boolean, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User, boolean, boolean, boolean, boolean, dl7, iwb):void");
    }

    public static de s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
        TextView textView;
        de M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
        eVar.showDialog(M);
        if (z && (textView = (TextView) M.d(-1)) != null) {
            lxb.X(textView, nwb.q7, null);
        }
        return M;
    }

    public static de t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, iwb iwbVar) {
        int i2;
        boolean z;
        SharedPreferences sharedPreferences = xi7.s1(njc.t0).Z3;
        final String p = cx7.p(j, j2, false);
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            if (sharedPreferences.contains("color_" + p)) {
                i2 = j07.g("color_", p, sharedPreferences, -16776961);
            } else if (gi3.y(j)) {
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
        LinearLayout l = lu2.l(activity, 1);
        String[] strArr = {kh6.M0(2131751970, null), kh6.M0(2131751975, null), kh6.M0(2131751964, null), kh6.M0(2131751976, null), kh6.M0(2131751977, null), kh6.M0(2131751978, null), kh6.M0(2131751966, null), kh6.M0(2131751971, null), kh6.M0(2131751965, null)};
        final int[] iArr = {i2};
        for (int i4 = 0; i4 < 9; i4++) {
            qa9 qa9Var = new qa9(activity, iwbVar);
            qa9Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            qa9Var.setTag(Integer.valueOf(i4));
            int i5 = mtb.e[i4];
            qa9Var.a(i5, i5);
            String str = strArr[i4];
            if (i2 == mtb.f[i4]) {
                z = true;
            } else {
                z = false;
            }
            qa9Var.b(str, z);
            l.addView(qa9Var);
            qa9Var.setOnClickListener(new hg(l, iArr));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, activity);
        String M0 = kh6.M0(2131748724, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(kh6.M0(2131745214, null), new vd() {
            @Override
            public final void m(de deVar2, int i6) {
                SharedPreferences.Editor edit = xi7.s1(njc.t0).Z3.edit();
                long j3 = j;
                int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                int[] iArr2 = iArr;
                if (i7 != 0) {
                    edit.putInt(k10.i("color_", p), iArr2[0]);
                    cx7.n(njc.t0).f(j3, j2);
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
                    cx7.n(njc.t0).g(i8);
                }
                edit.commit();
                runnable.run();
            }
        });
        alertDialog$Builder.h(kh6.M0(2131748723, null), new fg(j, i, runnable, (byte) 1));
        if (i3 != 0) {
            alertDialog$Builder.g(kh6.M0(2131751558, null), new o(p, runnable, (byte) 5));
        }
        return deVar;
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
        String M0 = kh6.M0(2131751746, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.a0("ContactNotRegistered", null, 2131751747, sx2.m(0, str, str2));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.j(kh6.M0(2131748912, null), new uf((byte) 0, str3, eVar));
        eVar.showDialog(deVar);
    }

    public static de u0(Context context, String str, boolean z) {
        if (context == null || str == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = kh6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = str;
        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        if (z) {
            alertDialog$Builder.g(kh6.M0(2131743409, null), new kh(context, (byte) 1));
        }
        return alertDialog$Builder.o();
    }

    public static AlertDialog$Builder v(Activity activity, final fl7 fl7Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        int i = nwb.L5;
        alertDialog$Builder.l(2131624121, 72, nwb.x0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.a.U = bm.V2(kh6.M0(2131751732, null));
        alertDialog$Builder.j(kh6.M0(2131751731, null), new vd() {
            @Override
            public final void m(de deVar, int i2) {
                byte b = r2;
                fl7 fl7Var2 = fl7Var;
                switch (b) {
                    case 0:
                        fl7Var2.a(1);
                        return;
                    default:
                        fl7Var2.a(0);
                        return;
                }
            }
        });
        alertDialog$Builder.g(kh6.M0(2131751730, null), new vd() {
            @Override
            public final void m(de deVar, int i2) {
                byte b = r2;
                fl7 fl7Var2 = fl7Var;
                switch (b) {
                    case 0:
                        fl7Var2.a(1);
                        return;
                    default:
                        fl7Var2.a(0);
                        return;
                }
            }
        });
        return alertDialog$Builder;
    }

    public static void v0(by7 by7Var, by7 by7Var2, by7 by7Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, by7Var2.getValue());
        calendar.set(1, by7Var3.getValue());
        by7Var.setMinValue(1);
        by7Var.setMaxValue(calendar.getActualMaximum(5));
    }

    public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, wf wfVar) {
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        final by7 by7Var = new by7(context, null);
        final by7 by7Var2 = new by7(context, null);
        final by7 by7Var3 = new by7(context, null);
        linearLayout.addView(by7Var2, k1f.l(0.3f, 0, -2));
        by7Var2.setOnScrollListener(new yx7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                by7 by7Var4 = by7Var3;
                by7 by7Var5 = by7Var;
                by7 by7Var6 = by7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            dk.d(by7Var6, by7Var5, by7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            dk.d(by7Var6, by7Var5, by7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            dk.d(by7Var6, by7Var5, by7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        by7Var.setMinValue(0);
        by7Var.setMaxValue(11);
        linearLayout.addView(by7Var, k1f.l(0.3f, 0, -2));
        by7Var.setFormatter(new e((byte) 22));
        by7Var.setOnValueChangedListener(new lg(by7Var2, by7Var, by7Var3, (byte) 0));
        by7Var.setOnScrollListener(new yx7() {
            @Override
            public final void b(int i7) {
                byte b = r5;
                by7 by7Var4 = by7Var3;
                by7 by7Var5 = by7Var;
                by7 by7Var6 = by7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i7 == 0) {
                            dk.d(by7Var6, by7Var5, by7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i7 == 0) {
                            dk.d(by7Var6, by7Var5, by7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i7 == 0) {
                            dk.d(by7Var6, by7Var5, by7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i7 = calendar.get(1);
        by7Var3.setMinValue(i + i7);
        by7Var3.setMaxValue(i2 + i7);
        by7Var3.setValue(i7 + i3);
        linearLayout.addView(by7Var3, k1f.l(0.4f, 0, -2));
        by7Var3.setOnValueChangedListener(new lg(by7Var2, by7Var, by7Var3, (byte) 1));
        by7Var3.setOnScrollListener(new yx7() {
            @Override
            public final void b(int i72) {
                byte b = r5;
                by7 by7Var4 = by7Var3;
                by7 by7Var5 = by7Var;
                by7 by7Var6 = by7Var2;
                boolean z2 = z;
                switch (b) {
                    case 0:
                        if (z2 && i72 == 0) {
                            dk.d(by7Var6, by7Var5, by7Var4);
                            return;
                        }
                        return;
                    case 1:
                        if (z2 && i72 == 0) {
                            dk.d(by7Var6, by7Var5, by7Var4);
                            return;
                        }
                        return;
                    default:
                        if (z2 && i72 == 0) {
                            dk.d(by7Var6, by7Var5, by7Var4);
                            return;
                        }
                        return;
                }
            }
        });
        v0(by7Var2, by7Var, by7Var3);
        if (z) {
            d(by7Var2, by7Var, by7Var3);
        }
        if (i4 != -1) {
            by7Var2.setValue(i4);
            by7Var.setValue(i5);
            by7Var3.setValue(i6);
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(kh6.M0(2131745214, null), new mg(z, by7Var2, by7Var, by7Var3, wfVar));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        return alertDialog$Builder;
    }

    public static void x(Context context, String str, String str2, long j, bk bkVar) {
        if (context == null) {
            return;
        }
        int x0 = nwb.x0(null, nwb.j5, false);
        int x02 = nwb.x0(null, nwb.h5, false);
        nwb.x0(null, nwb.yj, false);
        nwb.x0(null, nwb.Cj, false);
        nwb.x0(null, nwb.E8, false);
        nwb.x0(null, nwb.G8, false);
        nwb.x0(null, nwb.i6, false);
        int x03 = nwb.x0(null, nwb.Hi, false);
        int x04 = nwb.x0(null, nwb.Di, false);
        int x05 = nwb.x0(null, nwb.Fi, false);
        oo6 oo6Var = new oo6(context, null);
        ((vy0) oo6Var.a).u0 = false;
        by7 by7Var = new by7(context, null);
        by7Var.setTextColor(x0);
        by7Var.setTextOffset(bm.M(10.0f));
        by7Var.setItemCount(5);
        by7 by7Var2 = new by7(context, null);
        by7Var2.setItemCount(5);
        by7Var2.setTextColor(x0);
        by7Var2.setTextOffset(-bm.M(10.0f));
        by7 by7Var3 = new by7(context, null);
        by7Var3.setItemCount(5);
        by7Var3.setTextColor(x0);
        by7Var3.setTextOffset(-bm.M(34.0f));
        by7 by7Var4 = by7Var;
        ui uiVar = new ui(context, by7Var4, by7Var2, by7Var3, (byte) 2);
        uiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        uiVar.addView(frameLayout, k1f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(x0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        frameLayout.addView(textView, k1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        uiVar.addView(linearLayout, k1f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar = Calendar.getInstance();
        ac acVar = new ac(context, (byte) 2);
        linearLayout.addView(by7Var4, k1f.l(0.5f, 0, 270));
        by7Var4.setMinValue(0);
        by7Var4.setMaxValue(365);
        by7Var4.setWrapSelectorWheel(false);
        by7Var4.setFormatter(new e((byte) 25));
        cf cfVar = new cf(by7Var4, by7Var2, by7Var3, (byte) 1);
        by7Var4.setOnValueChangedListener(cfVar);
        by7Var2.setMinValue(0);
        by7Var2.setMaxValue(23);
        linearLayout.addView(by7Var2, k1f.l(0.2f, 0, 270));
        by7Var2.setFormatter(new e((byte) 26));
        by7Var2.setOnValueChangedListener(cfVar);
        by7Var3.setMinValue(0);
        by7Var3.setMaxValue(59);
        by7Var3.setValue(0);
        by7Var3.setFormatter(new e((byte) 27));
        linearLayout.addView(by7Var3, k1f.l(0.3f, 0, 270));
        by7Var3.setOnValueChangedListener(cfVar);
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
                by7Var3.setValue(calendar.get(12));
                by7Var2.setValue(calendar.get(11));
                by7Var4 = by7Var4;
                by7Var4.setValue(timeInMillis);
            } else {
                by7Var4 = by7Var4;
            }
        }
        g(null, null, 0L, 0L, 0, by7Var4, by7Var2, by7Var3);
        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        acVar.setGravity(17);
        acVar.setTextColor(x03);
        acVar.setTextSize(1, 14.0f);
        acVar.setTypeface(bm.o());
        int M = bm.M(8.0f);
        acVar.setBackgroundDrawable(nwb.i0(M, M, M, M, x04, x05, x05));
        acVar.setText(str2);
        uiVar.addView(acVar, k1f.t(-1, 48, 83, 16, 15, 16, 16));
        acVar.setOnClickListener(new rg(by7Var4, by7Var2, by7Var3, calendar, bkVar, oo6Var, (byte) 0));
        vy0 vy0Var = (vy0) oo6Var.a;
        vy0Var.N = uiVar;
        vy0Var.show();
        vy0Var.o0(x02);
        vy0Var.H(x02);
    }

    public static void y(final org.telegram.ui.ActionBar.e r44, final org.telegram.tgnet.TLRPC.User r45, final org.telegram.tgnet.TLRPC.Chat r46, final org.telegram.tgnet.TLRPC.EncryptedChat r47, final org.telegram.tgnet.TLRPC.ChatFull r48, final long r49, final defpackage.pa7 r51, final android.util.SparseArray[] r52, final defpackage.ka7 r53, final int r54, final int r55, org.telegram.tgnet.TLRPC.ChannelParticipant[] r56, final java.lang.Runnable r57, final defpackage.sn1 r58, final defpackage.iwb r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk.y(org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$EncryptedChat, org.telegram.tgnet.TLRPC$ChatFull, long, pa7, android.util.SparseArray[], ka7, int, int, org.telegram.tgnet.TLRPC$ChannelParticipant[], java.lang.Runnable, sn1, iwb):void");
    }

    public static de z(LaunchActivity launchActivity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
        String M0 = kh6.M0(2131748452, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131748453, null);
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.j(kh6.M0(2131748455, null), new ke(launchActivity, (byte) 2));
        return deVar;
    }
}
