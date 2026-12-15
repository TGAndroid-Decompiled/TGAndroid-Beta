package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class jgb implements jmb {
    public final dg9 a;
    public final o09 b;
    public final int[] c;
    public final boolean d;
    public igb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public jgb(dg9 dg9Var, boolean z) {
        this.c = new int[2];
        this.a = dg9Var;
        this.d = z;
        this.b = null;
    }

    public static jgb a(dg9 dg9Var) {
        return new jgb(dg9Var, false);
    }

    public final void b(kmb kmbVar) {
        View view = kmbVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof hgb) {
            int[] iArr = this.c;
            ((hgb) view).b(iArr);
            kmbVar.h = iArr[0];
            kmbVar.i = iArr[1] - this.s;
        } else if (view instanceof bn0) {
            kmbVar.h = ((bn0) view).g3;
            kmbVar.i = (view.getMeasuredHeight() - kmbVar.g.getPaddingBottom()) - this.s;
        } else {
            kmbVar.h = view.getPaddingTop();
            kmbVar.i = (kmbVar.g.getMeasuredHeight() - kmbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void i(boolean z) {
        igb igbVar = this.e;
        if (igbVar != null) {
            igbVar.i(z);
        }
    }

    @Override
    public final void j0(long j, int i, ne8 ne8Var) {
        ArrayList arrayList;
        int i2 = 0;
        dg9 dg9Var = this.a;
        if (dg9Var != null) {
            if (dg9Var.getParent() instanceof lj3) {
                lj3 lj3Var = (lj3) dg9Var.getParent();
                if (lj3Var.k(j)) {
                    lj3Var.c0.add(ne8Var);
                    return;
                } else {
                    ne8Var.run();
                    return;
                }
            } else if (dg9Var.getParent() instanceof xca) {
                xca xcaVar = (xca) dg9Var.getParent();
                sh4 sh4Var = xcaVar.y;
                tca tcaVar = xcaVar.x;
                if (tcaVar != null && (arrayList = tcaVar.c) != null && sh4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            qca qcaVar = (qca) arrayList.get(i2);
                            if (qcaVar != null) {
                                TL_stories.StoryReaction storyReaction = qcaVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && si3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i2++;
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    if (i2 >= 0) {
                        int K0 = sh4Var.K0();
                        int M0 = sh4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            sh4Var.g1(i2, bm.M(60.0f));
                            dg9Var.post(ne8Var);
                            return;
                        }
                    }
                }
                ne8Var.run();
                return;
            }
        }
        if (this.d) {
            bgb O1 = lj7.s1(dlc.t0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            rv7.f(O1.a).k(rv7.A5, new Object[0]);
        }
        ne8Var.run();
    }

    @Override
    public final boolean w(long j, int i, int i2, int i3, kmb kmbVar) {
        lj3 lj3Var;
        ViewGroup viewGroup;
        boolean z;
        hmb hmbVar = null;
        kmbVar.a = null;
        kmbVar.b = null;
        kmbVar.c = null;
        kmbVar.e = null;
        dg9 dg9Var = this.a;
        if (dg9Var != null && (dg9Var.getParent() instanceof lj3)) {
            lj3Var = (lj3) dg9Var.getParent();
        } else {
            lj3Var = null;
        }
        if (lj3Var != null && !lj3Var.g()) {
            viewGroup = lj3Var.r;
        } else {
            viewGroup = dg9Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof kj3) {
                    kj3 kj3Var = (kj3) childAt;
                    if (kj3Var.F == j) {
                        kmbVar.a = childAt;
                        kmbVar.b = kj3Var.r;
                        kmbVar.m = kj3Var.P;
                        kmbVar.d = kj3Var.S;
                        lj3 lj3Var2 = (lj3) kj3Var.getParent().getParent();
                        kmbVar.g = lj3Var2;
                        kmbVar.i = 0.0f;
                        kmbVar.h = 0.0f;
                        kmbVar.k = 1.0f;
                        if (kj3Var.H && lj3Var2.g()) {
                            kmbVar.f = new mpa(new Path(), (byte) 18);
                            return true;
                        }
                        kmbVar.f = hmbVar;
                        return true;
                    }
                } else if (childAt instanceof ki3) {
                    ki3 ki3Var = (ki3) childAt;
                    ImageReceiver imageReceiver = ki3Var.Y1;
                    ci3 ci3Var = ki3Var.u0;
                    int i5 = (ki3Var.getDialogId() > j ? 1 : (ki3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && ki3Var.V())) {
                        kmbVar.a = childAt;
                        kmbVar.m = ci3Var;
                        kmbVar.b = imageReceiver;
                        kmbVar.g = (View) ki3Var.getParent();
                        if (z2) {
                            kmbVar.l = imageReceiver;
                            boolean z3 = ci3Var.w;
                        }
                        kmbVar.k = 1.0f;
                        b(kmbVar);
                        return true;
                    }
                } else if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    if (yd2Var.getMessageObject().f1() == i) {
                        kmbVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            kmbVar.c = yd2Var.Y7;
                        } else {
                            kmbVar.c = yd2Var.getPhotoImage();
                        }
                        kmbVar.g = (View) yd2Var.getParent();
                        kmbVar.k = 1.0f;
                        b(kmbVar);
                        return true;
                    }
                } else if (childAt instanceof lm1) {
                    lm1 lm1Var = (lm1) childAt;
                    if (lm1Var.getMessageObject().f1() == i) {
                        kmbVar.a = childAt;
                        if (lm1Var.getMessageObject().k.media.storyItem.noforwards) {
                            kmbVar.b = lm1Var.getPhotoImage();
                        } else {
                            kmbVar.c = lm1Var.getPhotoImage();
                        }
                        kmbVar.g = (View) lm1Var.getParent();
                        kmbVar.k = 1.0f;
                        b(kmbVar);
                        return true;
                    }
                } else if ((childAt instanceof tsa) && dg9Var != null) {
                    tsa tsaVar = (tsa) childAt;
                    ab7 messageObject = tsaVar.getMessageObject();
                    if ((tsaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.y4() && messageObject.f1() == i2 && messageObject.l.dialogId == j)) {
                        kf9 fastScroll = dg9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        kmbVar.a = childAt;
                        kmbVar.c = tsaVar.c;
                        kmbVar.e = new ed8(tsaVar, fastScroll, iArr, (byte) 15);
                        kmbVar.g = (View) tsaVar.getParent();
                        kmbVar.k = 1.0f;
                        b(kmbVar);
                        return true;
                    }
                } else if (childAt instanceof alc) {
                    alc alcVar = (alc) childAt;
                    if (alcVar.getDialogId() == j) {
                        vc0 vc0Var = alcVar.a;
                        kmbVar.a = vc0Var;
                        kmbVar.m = alcVar.U;
                        kmbVar.b = vc0Var.getImageReceiver();
                        kmbVar.g = (View) alcVar.getParent();
                        kmbVar.k = 1.0f;
                        b(kmbVar);
                        return true;
                    }
                } else if (childAt instanceof fc9) {
                    fc9 fc9Var = (fc9) childAt;
                    mf0 mf0Var = fc9Var.h;
                    if (fc9Var.E != j) {
                        continue;
                    } else {
                        if (mf0Var != null && mf0Var.getImageReceiver() != null && mf0Var.getImageReceiver().T != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (fc9Var.n == i2 && z) {
                            kmbVar.a = mf0Var;
                            kmbVar.c = mf0Var.getImageReceiver();
                            kmbVar.g = (View) fc9Var.getParent();
                            float alphaInternal = fc9Var.getAlphaInternal() * fc9Var.getAlpha();
                            kmbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                kmbVar.j = paint;
                                paint.setColor(cyb.u0(cyb.b5, fc9Var.getResourcesProvider()));
                            }
                            b(kmbVar);
                            return true;
                        } else if (!z) {
                            ec9 ec9Var = fc9Var.c;
                            kmbVar.a = ec9Var;
                            kmbVar.m = fc9Var.F;
                            kmbVar.b = ec9Var.getImageReceiver();
                            kmbVar.g = (View) fc9Var.getParent();
                            float alphaInternal2 = fc9Var.getAlphaInternal() * fc9Var.getAlpha();
                            kmbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                kmbVar.j = paint2;
                                paint2.setColor(cyb.u0(cyb.b5, fc9Var.getResourcesProvider()));
                            }
                            b(kmbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof g49) {
                    g49 g49Var = (g49) childAt;
                    if (g49Var.getDialogId() == j) {
                        kmbVar.a = g49Var;
                        kmbVar.m = g49Var.v0;
                        kmbVar.b = g49Var.n;
                        kmbVar.g = (View) g49Var.getParent();
                        kmbVar.k = 1.0f;
                        b(kmbVar);
                        return true;
                    }
                } else if (childAt instanceof vbb) {
                    vbb vbbVar = (vbb) childAt;
                    if (vbbVar.getPostInfo().b() == i2) {
                        kmbVar.a = vbbVar.getImageView();
                        kmbVar.m = vbbVar.getStoryAvatarParams();
                        kmbVar.c = vbbVar.getImageView().getImageReceiver();
                        kmbVar.g = (View) vbbVar.getParent();
                        kmbVar.k = 1.0f;
                        b(kmbVar);
                        return true;
                    }
                } else if (childAt instanceof eq6) {
                    eq6 eq6Var = (eq6) childAt;
                    if (eq6Var.getStoryItem() != null && eq6Var.getStoryItem().dialogId == j && eq6Var.getStoryItem().messageId == i) {
                        kmbVar.a = eq6Var.getAvatarImageView();
                        kmbVar.m = eq6Var.getStoryAvatarParams();
                        kmbVar.b = eq6Var.getAvatarImageView().getImageReceiver();
                        kmbVar.g = (View) eq6Var.getParent();
                        kmbVar.k = 1.0f;
                        b(kmbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                hmbVar = null;
            }
        }
        return false;
    }

    public jgb(o09 o09Var) {
        this.c = new int[2];
        this.b = o09Var;
        this.a = null;
    }
}
