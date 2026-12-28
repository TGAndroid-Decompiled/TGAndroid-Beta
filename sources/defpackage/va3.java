package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class va3 extends ma {
    public final byte d;
    public final Object e;

    public va3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        switch (this.d) {
            case 0:
                sa3 sa3Var = (sa3) ((xa3) this.e).n3.get(kg9Var.b());
                int i = sa3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && sa3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = kg9Var.f;
                if (i2 != 2 && i2 != 0) {
                    return true;
                }
                return false;
            case 2:
                int i3 = kg9Var.f;
                if (i3 == 1 || i3 == 2 || i3 == 4) {
                    return true;
                }
                return false;
            case 3:
                int i4 = kg9Var.f;
                if (i4 == 4 || i4 == 3 || i4 == 5) {
                    return true;
                }
                return false;
            case 4:
                return false;
            default:
                int i5 = kg9Var.f;
                if (i5 == 1 || i5 == 2 || i5 == 4 || i5 == 6) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((xa3) obj).n3.size();
            case 1:
                return ((nt) obj).h.size();
            case 2:
                return ((v71) obj).c.size();
            case 3:
                return ((kf6) obj).s.size();
            case 4:
                return ((vc9) obj).d.size();
            default:
                return ((SaveToGallerySettingsActivity) obj).s.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((sa3) ((xa3) obj).n3.get(i)).a;
            case 1:
                ArrayList arrayList = ((nt) obj).h;
                if (i >= 0 && i < arrayList.size()) {
                    return ((mt) arrayList.get(i)).a;
                }
                return 0;
            case 2:
                return ((u71) ((v71) obj).c.get(i)).a;
            case 3:
                ArrayList arrayList2 = ((kf6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    return ((ef6) arrayList2.get(i)).a;
                }
                return 2;
            case 4:
                return ((mc9) ((vc9) obj).d.get(i)).a;
            default:
                return ((k1a) ((SaveToGallerySettingsActivity) obj).s.get(i)).a;
        }
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        float f;
        boolean z2;
        boolean z3;
        String m;
        boolean z4;
        float f2;
        float f3;
        int i2;
        boolean z5;
        boolean z6;
        CharSequence charSequence;
        Boolean bool = null;
        String str = null;
        bool = null;
        int i3 = 0;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        i3 = 0;
        boolean z10 = true;
        switch (this.d) {
            case 0:
                xa3 xa3Var = (xa3) this.e;
                ArrayList arrayList = xa3Var.n3;
                int b = kg9Var.b();
                View view = kg9Var.a;
                sa3 sa3Var = (sa3) arrayList.get(b);
                int i4 = kg9Var.f;
                if (i4 == 0) {
                    s71 s71Var = (s71) view;
                    if (xa3Var.r3 != null) {
                        s71Var.e(xa3Var.u3, xa3Var.i3, xa3Var.s3);
                    }
                    xa3Var.i3 = false;
                    return;
                } else if (i4 == 1) {
                    ((za3) view).a.setText(sa3Var.f);
                    return;
                } else if (i4 == 2) {
                    qa3 qa3Var = (qa3) view;
                    int i5 = sa3Var.d;
                    int i6 = sa3Var.e;
                    int i7 = sa3Var.c;
                    CharSequence charSequence2 = sa3Var.f;
                    String str2 = sa3Var.g;
                    int i8 = i + 1;
                    if (i8 < b() && ((sa3) arrayList.get(i8)).a == i4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = qa3Var.a;
                    if (i7 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = aje.I.o();
                        rb7 rb7Var = new rb7((byte) 1);
                        rb7Var.b(i5, i6);
                        rb7Var.b = o;
                        imageView.setBackground(rb7Var);
                        imageView.setImageResource(i7);
                    }
                    qa3Var.b.setText(charSequence2);
                    qa3Var.d.setText(str2);
                    qa3Var.e = z;
                    qa3Var.setWillNotDraw(!z);
                    int i9 = sa3Var.h;
                    if (i9 >= 0) {
                        wa3[] wa3VarArr = xa3Var.r3;
                        if (i9 >= wa3VarArr.length || wa3VarArr[i9].c > 0) {
                            bool = Boolean.valueOf(xa3Var.t3[i9]);
                        }
                    }
                    ImageView imageView2 = qa3Var.c;
                    if (bool == null) {
                        imageView2.setVisibility(8);
                        return;
                    }
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator animate = imageView2.animate();
                    if (bool.booleanValue()) {
                        f = 0.0f;
                    } else {
                        f = 180.0f;
                    }
                    animate.rotation(f).setDuration(360L).setInterpolator(h63.h).start();
                    return;
                } else if (i4 == 3) {
                    ((jge) view).setText(sa3Var.f);
                    return;
                } else if (i4 == 4) {
                    ((zl5) view).setText(sa3Var.f);
                    return;
                } else if (i4 == 5) {
                    ((tfe) view).k(sa3Var.f.toString(), false);
                    return;
                } else if (i4 == 6) {
                    ((ya3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                if (i >= 0 && i < ((nt) this.e).h.size()) {
                    mt mtVar = (mt) ((nt) this.e).h.get(i);
                    int i10 = i + 1;
                    if (i10 < ((nt) this.e).h.size() && ((mt) ((nt) this.e).h.get(i10)).a == mtVar.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    int i11 = kg9Var.f;
                    if (i11 == 0) {
                        ((zl5) kg9Var.a).setText(mtVar.c);
                        return;
                    } else if (i11 == 2) {
                        jge jgeVar = (jge) kg9Var.a;
                        if (TextUtils.isEmpty(mtVar.c)) {
                            jgeVar.setFixedSize(12);
                            jgeVar.setText(null);
                            return;
                        }
                        jgeVar.setFixedSize(0);
                        jgeVar.setText(mtVar.c);
                        return;
                    } else if (i11 == 1) {
                        xfe xfeVar = (xfe) kg9Var.a;
                        byte b2 = mtVar.d;
                        if (b2 == 1) {
                            z3 = ((nt) this.e).d.keep_archived_unmuted;
                            xfeVar.setCheckBoxIcon(0);
                        } else if (b2 == 4) {
                            z3 = ((nt) this.e).d.keep_archived_folders;
                            xfeVar.setCheckBoxIcon(0);
                        } else if (b2 == 7) {
                            nt ntVar = (nt) this.e;
                            boolean z11 = ntVar.d.archive_and_mute_new_noncontact_peers;
                            if (!ntVar.getUserConfig().p() && !((nt) this.e).getMessagesController().r4.b1.f) {
                                i3 = 2131232544;
                            }
                            xfeVar.setCheckBoxIcon(i3);
                            z3 = z11;
                        } else {
                            return;
                        }
                        xfeVar.f(mtVar.c, z3, z2);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                v71 v71Var = (v71) this.e;
                ArrayList arrayList2 = v71Var.c;
                if (((u71) arrayList2.get(i)).a == 2) {
                    y5f y5fVar = (y5f) kg9Var.a;
                    n71 n71Var = ((u71) arrayList2.get(i)).c;
                    TLObject f22 = v71Var.getMessagesController().f2(n71Var.a);
                    if (f22 instanceof qzc) {
                        qzc qzcVar = (qzc) f22;
                        if (qzcVar.self) {
                            m = ki6.M0(2131745463, null);
                        } else {
                            m = hx2.m(0, qzcVar.first_name, qzcVar.last_name);
                        }
                        str = m;
                    } else if (f22 instanceof tub) {
                        str = ((tub) f22).title;
                    }
                    y5fVar.setSelfAsSavedMessages(true);
                    String f4 = p71.f(n71Var.b);
                    if (i == arrayList2.size() - 1 || ((u71) arrayList2.get(i + 1)).a == 2) {
                        z9 = true;
                    }
                    y5fVar.e(f22, str, f4, z9);
                    return;
                }
                return;
            case 3:
                ArrayList arrayList3 = ((kf6) this.e).s;
                if (i >= 0 && i < arrayList3.size()) {
                    ef6 ef6Var = (ef6) arrayList3.get(i);
                    int i12 = kg9Var.f;
                    View view2 = kg9Var.a;
                    if (i12 == 0) {
                        ((zl5) view2).setText(ef6Var.c);
                        return;
                    } else if (i12 == 1) {
                        ((if6) view2).a();
                        return;
                    } else if (i12 == 2) {
                        jge jgeVar2 = (jge) view2;
                        String str3 = ef6Var.c;
                        if (TextUtils.isEmpty(str3)) {
                            jgeVar2.setFixedSize(12);
                        } else {
                            jgeVar2.setFixedSize(0);
                        }
                        jgeVar2.setText(str3);
                        jgeVar2.setContentDescription(str3);
                        jgeVar2.setBackground(null);
                        return;
                    } else if (i12 != 3 && i12 != 4) {
                        if (i12 == 5) {
                            tfe tfeVar = (tfe) view2;
                            if (ef6Var.f) {
                                tfeVar.l(ef6Var.c, gj7.g1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i13 = i + 1;
                        if (i13 < arrayList3.size() && ((ef6) arrayList3.get(i13)).a != 2) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        jf6 jf6Var = (jf6) view2;
                        Switch r2 = jf6Var.f;
                        ImageView imageView3 = jf6Var.e;
                        vo voVar = jf6Var.d;
                        ImageView imageView4 = jf6Var.a;
                        yb ybVar = jf6Var.c;
                        int i14 = ef6Var.a;
                        String str4 = ef6Var.c;
                        int i15 = ef6Var.e;
                        ji2 ji2Var = jf6Var.h;
                        if (i14 == 3) {
                            ji2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(ef6Var.d);
                            ybVar.setText(str4);
                            if (Integer.bitCount(i15) > 1) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            jf6Var.w = z5;
                            if (z5) {
                                jf6Var.c(ef6Var, false);
                                voVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                voVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            ybVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(crh.e(i15), false);
                            if (Integer.bitCount(i15) > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            jf6Var.r = z6;
                        } else {
                            ji2Var.setVisibility(0);
                            ji2Var.a(crh.e(i15), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            voVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            ybVar.setText(str4);
                            float M = nm.M(41.0f);
                            if (ki6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            ybVar.setTranslationX(M * f2);
                            jf6Var.w = false;
                            jf6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jf6Var.b.getLayoutParams();
                        if (ef6Var.a == 3) {
                            if (ki6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = nm.M(f3);
                        jf6Var.n = z4;
                        if (z4 || jf6Var.r) {
                            z10 = false;
                        }
                        jf6Var.setWillNotDraw(z10);
                        jf6Var.b(crh.f(), false);
                        return;
                    }
                }
                return;
            case 4:
                int i16 = kg9Var.f;
                if (i16 == 0 || i16 == 3) {
                    tc9 tc9Var = (tc9) kg9Var.a;
                    tc9Var.setScaleX(1.0f);
                    tc9Var.setScaleY(1.0f);
                    tc9Var.d(i, ((mc9) ((vc9) this.e).d.get(i)).c);
                    return;
                }
                return;
            default:
                View view3 = kg9Var.a;
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.e;
                ArrayList arrayList4 = saveToGallerySettingsActivity.s;
                if (((k1a) arrayList4.get(i)).a == 1) {
                    tfe tfeVar2 = (tfe) view3;
                    if (saveToGallerySettingsActivity.w.size() > 0) {
                        z7 = true;
                    }
                    tfeVar2.setNeedDivider(z7);
                    return;
                } else if (((k1a) arrayList4.get(i)).a == 6) {
                    xfe xfeVar2 = (xfe) view3;
                    n1a k0 = saveToGallerySettingsActivity.k0();
                    if (i == saveToGallerySettingsActivity.e) {
                        xfeVar2.f(ki6.M0(2131745482, null), k0.a, true);
                        int i17 = aje.Uj;
                        xfeVar2.c(saveToGallerySettingsActivity.getThemedColor(i17), 2131232153);
                        saveToGallerySettingsActivity.j0(xfeVar2, i17);
                        return;
                    }
                    xfeVar2.f(ki6.M0(2131745475, null), k0.b, false);
                    int i18 = aje.Rj;
                    xfeVar2.c(saveToGallerySettingsActivity.getThemedColor(i18), 2131232156);
                    saveToGallerySettingsActivity.j0(xfeVar2, i18);
                    return;
                } else if (((k1a) arrayList4.get(i)).a == 7) {
                    jge jgeVar3 = (jge) view3;
                    if (i == saveToGallerySettingsActivity.h) {
                        long j = saveToGallerySettingsActivity.k0().c;
                        if (saveToGallerySettingsActivity.c != null) {
                            jgeVar3.setText(ki6.a0("SaveToGalleryVideoHintCurrent", null, 2131745478, new Object[0]));
                            return;
                        }
                        int i19 = saveToGallerySettingsActivity.a;
                        if (i19 == 1) {
                            jgeVar3.setText(ki6.a0("SaveToGalleryVideoHintUser", null, 2131745476, new Object[0]));
                            return;
                        } else if (i19 == 4) {
                            jgeVar3.setText(ki6.a0("SaveToGalleryVideoHintChannels", null, 2131745479, new Object[0]));
                            return;
                        } else if (i19 == 2) {
                            jgeVar3.setText(ki6.a0("SaveToGalleryVideoHintGroup", null, 2131745477, new Object[0]));
                            return;
                        } else {
                            return;
                        }
                    }
                    jgeVar3.setText(((k1a) arrayList4.get(i)).d);
                    return;
                } else if (((k1a) arrayList4.get(i)).a == 5) {
                    ((zl5) view3).setText(((k1a) arrayList4.get(i)).d);
                    return;
                } else if (((k1a) arrayList4.get(i)).a == 2) {
                    y5f y5fVar2 = (y5f) view3;
                    m1a m1aVar = ((k1a) arrayList4.get(i)).c;
                    Object f23 = saveToGallerySettingsActivity.getMessagesController().f2(m1aVar.d);
                    if (f23 instanceof qzc) {
                        qzc qzcVar2 = (qzc) f23;
                        if (qzcVar2.self) {
                            charSequence = ki6.M0(2131745463, null);
                        } else {
                            charSequence = hx2.m(0, qzcVar2.first_name, qzcVar2.last_name);
                        }
                    } else if (f23 instanceof tub) {
                        charSequence = ((tub) f23).title;
                    } else {
                        charSequence = null;
                    }
                    y5fVar2.setSelfAsSavedMessages(true);
                    StringBuilder sb = new StringBuilder();
                    if (m1aVar.a()) {
                        if (m1aVar.a) {
                            sb.append(ki6.M0(2131745482, null));
                        }
                        if (m1aVar.b) {
                            if (sb.length() != 0) {
                                sb.append(", ");
                            }
                            long j2 = m1aVar.c;
                            if (j2 > 0 && j2 < 4194304000L) {
                                sb.append(ki6.a0("SaveToGalleryVideosUpTo", null, 2131745474, nm.j0(j2, true, false)));
                            } else {
                                sb.append(ki6.a0("SaveToGalleryVideos", null, 2131745475, new Object[0]));
                            }
                        }
                    } else {
                        sb.append(ki6.M0(2131745483, null));
                    }
                    if (i == arrayList4.size() - 1 || ((k1a) arrayList4.get(i + 1)).a == 2) {
                        z8 = true;
                    }
                    y5fVar2.e(f23, charSequence, sb, z8);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        tfe tfeVar;
        View jgeVar;
        View view;
        int i2;
        View view2;
        View jf6Var;
        View view3;
        xfe xfeVar;
        int i3;
        float f;
        TLObject O0;
        yka ykaVar;
        byte b = this.d;
        View view4 = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                xa3 xa3Var = (xa3) obj;
                wie wieVar = xa3Var.r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            tfeVar = new qa3(xa3Var.z3, xa3Var.getContext());
                                        } else {
                                            View g82Var = new g82(xa3Var.getContext(), (byte) 6);
                                            int i4 = aje.X5;
                                            int i5 = xa3.A3;
                                            cke.h(i4, xa3Var.r2, g82Var);
                                            tfeVar = g82Var;
                                        }
                                    } else {
                                        ?? view5 = new View(xa3Var.getContext());
                                        view5.a = new Path();
                                        Paint paint = new Paint(1);
                                        view5.b = paint;
                                        view5.c = true;
                                        paint.setShadowLayer(nm.M(1.0f), 0.0f, nm.M(-0.66f), 251658240);
                                        paint.setColor(aje.v0(null, aje.X5, false));
                                        tfeVar = view5;
                                    }
                                } else {
                                    tfe tfeVar2 = new tfe(xa3Var.getContext());
                                    cke.W(tfeVar2.getTextView(), aje.j7, wieVar);
                                    cke.h(aje.X5, wieVar, tfeVar2);
                                    tfeVar = tfeVar2;
                                }
                            } else {
                                View zl5Var = new zl5(xa3Var.getContext());
                                cke.h(aje.X5, wieVar, zl5Var);
                                tfeVar = zl5Var;
                            }
                        } else {
                            tfeVar = new jge(xa3Var.getContext());
                        }
                    } else {
                        Context context = xa3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        cke.X(textView, aje.s6, null);
                        frameLayout.addView(textView, nqh.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        tfeVar = frameLayout;
                    }
                } else {
                    Context context2 = xa3Var.getContext();
                    int[] iArr = ab3.s;
                    ua3 ua3Var = new ua3(this, context2, iArr.length, iArr, ab3.w);
                    xa3Var.y3 = ua3Var;
                    ua3Var.setInterceptTouch(false);
                    View view6 = xa3Var.y3;
                    view6.setTag(-33024);
                    tfeVar = view6;
                }
                return new kg9(tfeVar);
            case 1:
                nt ntVar = (nt) obj;
                if (i == 0) {
                    jgeVar = new zl5(ntVar.getParentActivity());
                } else if (i == 1) {
                    jgeVar = new xfe(ntVar.getParentActivity());
                } else {
                    jgeVar = new jge(ntVar.getParentActivity());
                }
                return new kg9(jgeVar);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                i2 = -2;
                                view = null;
                                return ss6.i(view, view, -1, i2);
                            }
                            tfe tfeVar3 = new tfe(viewGroup.getContext());
                            tfeVar3.k(ki6.M0(2131747480, null), false);
                            tfeVar3.g(-1, aje.j7);
                            cke.h(aje.X5, null, tfeVar3);
                            view2 = tfeVar3;
                        } else {
                            view2 = new yka(viewGroup.getContext(), (g59) null);
                        }
                    } else {
                        View y5fVar = new y5f(4, 0, null, viewGroup.getContext(), false, false);
                        cke.h(aje.X5, null, y5fVar);
                        view = y5fVar;
                        i2 = -2;
                        return ss6.i(view, view, -1, i2);
                    }
                } else {
                    tfe tfeVar4 = new tfe(viewGroup.getContext());
                    tfeVar4.o(2131232114, ki6.M0(2131747488, null), true);
                    tfeVar4.g(aje.p6, aje.o6);
                    cke.h(aje.X5, null, tfeVar4);
                    view2 = tfeVar4;
                }
                view = view2;
                i2 = -2;
                return ss6.i(view, view, -1, i2);
            case 3:
                kf6 kf6Var = (kf6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    jf6Var = new zl5(context3);
                } else if (i == 1) {
                    jf6Var = new if6(kf6Var, context3);
                } else if (i == 2) {
                    jf6Var = new jge(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        jf6Var = new tfe(23, null, context3, false, true);
                    } else {
                        jf6Var = null;
                    }
                } else {
                    jf6Var = new jf6(kf6Var, context3);
                }
                return new kg9(jf6Var);
            case 4:
                vc9 vc9Var = (vc9) obj;
                if (i != 1) {
                    if (i != 2) {
                        view3 = new tc9(vc9Var, vc9Var.getContext());
                    } else {
                        vc9Var.W = new u6a(vc9Var, vc9Var.getContext());
                        f73 f73Var = new f73(vc9Var, vc9Var.getContext());
                        vc9Var.z0 = f73Var;
                        f73Var.setImageResource(2131232340);
                        vc9Var.z0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = vc9Var.Q0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            cke.s(vc9Var.z0, aje.b5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            vc9Var.z0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        f73 f73Var2 = vc9Var.z0;
                        int M = nm.M(28.0f);
                        int i6 = aje.c6;
                        cke.R(f73Var2, aje.g0(M, 0, ro2.p(aje.v0(null, i6, false), 40)), null, cke.g(i6, 40), null);
                        vc9Var.z0.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
                        vc9Var.z0.setContentDescription(ki6.M0(2131754879, null));
                        vc9Var.W.addView(vc9Var.z0, nqh.e(30, 30, 17));
                        vc9Var.z0.setOnClickListener(new View.OnClickListener(this) {
                            public final va3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view7) {
                                byte b3 = r2;
                                va3 va3Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view7.getLocationOnScreen(new int[2]);
                                        view7.getMeasuredWidth();
                                        view7.getMeasuredHeight();
                                        new lt8(((vc9) va3Var.e).x0, 4, true).show();
                                        return;
                                    default:
                                        ((vc9) va3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view3 = vc9Var.W;
                    }
                } else {
                    vc9Var.V = new FrameLayout(vc9Var.getContext());
                    qt8 qt8Var = new qt8(0, null, vc9Var.getContext());
                    vc9Var.y0 = qt8Var;
                    int v0 = aje.v0(null, aje.z8, false);
                    int i7 = aje.b5;
                    qt8Var.setColor(ro2.f(0.7f, v0, aje.v0(null, i7, false)));
                    cke.s(vc9Var.y0, i7, null, PorterDuff.Mode.MULTIPLY);
                    vc9Var.y0.setScaleX(0.0f);
                    vc9Var.y0.setScaleY(0.0f);
                    vc9Var.y0.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
                    vc9Var.V.addView(vc9Var.y0, nqh.e(26, 26, 17));
                    vc9Var.y0.setOnClickListener(new View.OnClickListener(this) {
                        public final va3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view7) {
                            byte b3 = r2;
                            va3 va3Var = this.b;
                            switch (b3) {
                                case 0:
                                    view7.getLocationOnScreen(new int[2]);
                                    view7.getMeasuredWidth();
                                    view7.getMeasuredHeight();
                                    new lt8(((vc9) va3Var.e).x0, 4, true).show();
                                    return;
                                default:
                                    ((vc9) va3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view3 = vc9Var.V;
                }
                int topOffset = ((vc9Var.getLayoutParams().height - ((int) vc9Var.getTopOffset())) - vc9Var.getPaddingTop()) - vc9Var.getPaddingBottom();
                view3.setLayoutParams(new wf9(topOffset - nm.M(12.0f), topOffset));
                return new kg9(view3);
            default:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                switch (i) {
                    case 1:
                        tfe tfeVar5 = new tfe(viewGroup.getContext());
                        tfeVar5.o(2131232114, ki6.M0(2131747488, null), true);
                        tfeVar5.g(aje.p6, aje.o6);
                        cke.h(aje.X5, null, tfeVar5);
                        xfeVar = tfeVar5;
                        view4 = xfeVar;
                        i3 = -2;
                        break;
                    case 2:
                        y5f y5fVar2 = new y5f(4, 0, null, viewGroup.getContext(), false, false);
                        cke.h(aje.X5, null, y5fVar2);
                        view4 = y5fVar2;
                        i3 = -2;
                        break;
                    case 3:
                        xfeVar = new yka(viewGroup.getContext(), (g59) null);
                        view4 = xfeVar;
                        i3 = -2;
                        break;
                    case 4:
                        tfe tfeVar6 = new tfe(viewGroup.getContext());
                        tfeVar6.k(ki6.M0(2131747480, null), false);
                        tfeVar6.g(-1, aje.j7);
                        cke.h(aje.X5, null, tfeVar6);
                        xfeVar = tfeVar6;
                        view4 = xfeVar;
                        i3 = -2;
                        break;
                    case 5:
                        zl5 zl5Var2 = new zl5(viewGroup.getContext());
                        cke.h(aje.X5, null, zl5Var2);
                        xfeVar = zl5Var2;
                        view4 = xfeVar;
                        i3 = -2;
                        break;
                    case 6:
                        xfe xfeVar2 = new xfe(viewGroup.getContext());
                        cke.h(aje.X5, null, xfeVar2);
                        xfeVar = xfeVar2;
                        view4 = xfeVar;
                        i3 = -2;
                        break;
                    case 7:
                        view4 = new jge(viewGroup.getContext());
                        i3 = -2;
                        break;
                    case 8:
                        LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                        linearLayout.setOrientation(1);
                        a7a a7aVar = new a7a(saveToGallerySettingsActivity.getParentActivity());
                        FrameLayout frameLayout2 = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                        l1a l1aVar = new l1a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        l1aVar.setTextSize(nm.M(13.0f));
                        l1aVar.setText(nm.j0(524288L, true, false));
                        frameLayout2.addView(l1aVar, nqh.e(-2, -2, 83));
                        l1a l1aVar2 = new l1a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        l1aVar2.setTextSize(nm.M(13.0f));
                        frameLayout2.addView(l1aVar2, nqh.e(-2, -2, 81));
                        l1a l1aVar3 = new l1a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        l1aVar3.setTextSize(nm.M(13.0f));
                        l1aVar3.setText(nm.j0(4194304000L, true, false));
                        frameLayout2.addView(l1aVar3, nqh.e(-2, -2, 85));
                        long j = 4194304000L;
                        linearLayout.addView(frameLayout2, nqh.t(-1, 20, 0, 21, 10, 21, 0));
                        linearLayout.addView(a7aVar, nqh.t(-1, 38, 0, 5, 0, 5, 4));
                        long j2 = saveToGallerySettingsActivity.k0().c;
                        if (j2 >= 0 && j2 <= 4194304000L) {
                            j = j2;
                        }
                        a7aVar.setReportChanges(true);
                        long j3 = j;
                        a7aVar.setDelegate(new un2((byte) 16, this, a7aVar, l1aVar, l1aVar2, l1aVar3, false));
                        if (((float) j3) > 7.340032E7f) {
                            f = h50.B((float) (j3 - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                        } else {
                            f = (((float) (j3 - 524288)) / 1.0433331E8f) * 0.7f;
                        }
                        a7aVar.setProgress(f);
                        a7aVar.y.o(false, a7aVar.getProgress());
                        cke.h(aje.X5, null, linearLayout);
                        view4 = linearLayout;
                        i3 = -2;
                        break;
                    case 9:
                        x5f x5fVar = new x5f(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                        if (fj3.D(saveToGallerySettingsActivity.b)) {
                            O0 = gj7.w1(SaveToGallerySettingsActivity.h0(saveToGallerySettingsActivity)).b2(Long.valueOf(saveToGallerySettingsActivity.b));
                        } else {
                            O0 = gj7.w1(SaveToGallerySettingsActivity.i0(saveToGallerySettingsActivity)).O0(Long.valueOf(-saveToGallerySettingsActivity.b));
                        }
                        x5fVar.a(null, O0);
                        cke.h(aje.X5, saveToGallerySettingsActivity.getResourceProvider(), x5fVar);
                        ykaVar = x5fVar;
                        view4 = ykaVar;
                        i3 = -2;
                        break;
                    case 10:
                        ykaVar = new yka(viewGroup.getContext(), (g59) null);
                        view4 = ykaVar;
                        i3 = -2;
                        break;
                    default:
                        i3 = -2;
                        break;
                }
                return ss6.i(view4, view4, -1, i3);
        }
    }

    @Override
    public final void y(kg9 kg9Var) {
        int b;
        switch (this.d) {
            case 4:
                ArrayList arrayList = ((vc9) this.e).d;
                int i = kg9Var.f;
                if ((i == 0 || i == 3) && (b = kg9Var.b()) >= 0 && b < arrayList.size()) {
                    ((tc9) kg9Var.a).f(((mc9) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
