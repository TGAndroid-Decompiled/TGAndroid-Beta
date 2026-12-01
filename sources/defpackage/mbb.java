package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class mbb implements khb {
    public final ub9 a;
    public final fw8 b;
    public final int[] c;
    public final boolean d;
    public lbb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public mbb(ub9 ub9Var, boolean z) {
        this.c = new int[2];
        this.a = ub9Var;
        this.d = z;
        this.b = null;
    }

    public static mbb a(ub9 ub9Var) {
        return new mbb(ub9Var, false);
    }

    @Override
    public final void C(long j, int i, ga8 ga8Var) {
        ArrayList arrayList;
        int i2 = 0;
        ub9 ub9Var = this.a;
        if (ub9Var != null) {
            if (ub9Var.getParent() instanceof uh3) {
                uh3 uh3Var = (uh3) ub9Var.getParent();
                if (uh3Var.k(j)) {
                    uh3Var.c0.add(ga8Var);
                    return;
                } else {
                    ga8Var.run();
                    return;
                }
            } else if (ub9Var.getParent() instanceof v8a) {
                v8a v8aVar = (v8a) ub9Var.getParent();
                qf4 qf4Var = v8aVar.y;
                r8a r8aVar = v8aVar.x;
                if (r8aVar != null && (arrayList = r8aVar.c) != null && qf4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            o8a o8aVar = (o8a) arrayList.get(i2);
                            if (o8aVar != null) {
                                TL_stories.StoryReaction storyReaction = o8aVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && bh3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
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
                        int K0 = qf4Var.K0();
                        int M0 = qf4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            qf4Var.g1(i2, gl.M(60.0f));
                            ub9Var.post(ga8Var);
                            return;
                        }
                    }
                }
                ga8Var.run();
                return;
            }
        }
        if (this.d) {
            ebb O1 = fg7.s1(dgc.t0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            or7.f(O1.a).k(or7.y5, new Object[0]);
        }
        ga8Var.run();
    }

    public final void b(lhb lhbVar) {
        View view = lhbVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof kbb) {
            int[] iArr = this.c;
            ((kbb) view).b(iArr);
            lhbVar.h = iArr[0];
            lhbVar.i = iArr[1] - this.s;
        } else if (view instanceof dm0) {
            lhbVar.h = ((dm0) view).f3;
            lhbVar.i = (view.getMeasuredHeight() - lhbVar.g.getPaddingBottom()) - this.s;
        } else {
            lhbVar.h = view.getPaddingTop();
            lhbVar.i = (lhbVar.g.getMeasuredHeight() - lhbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void j(boolean z) {
        lbb lbbVar = this.e;
        if (lbbVar != null) {
            lbbVar.j(z);
        }
    }

    @Override
    public final boolean n(long j, int i, int i2, int i3, lhb lhbVar) {
        uh3 uh3Var;
        ViewGroup viewGroup;
        boolean z;
        ihb ihbVar = null;
        lhbVar.a = null;
        lhbVar.b = null;
        lhbVar.c = null;
        lhbVar.e = null;
        ub9 ub9Var = this.a;
        if (ub9Var != null && (ub9Var.getParent() instanceof uh3)) {
            uh3Var = (uh3) ub9Var.getParent();
        } else {
            uh3Var = null;
        }
        if (uh3Var != null && !uh3Var.g()) {
            viewGroup = uh3Var.r;
        } else {
            viewGroup = ub9Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof th3) {
                    th3 th3Var = (th3) childAt;
                    if (th3Var.F == j) {
                        lhbVar.a = childAt;
                        lhbVar.b = th3Var.r;
                        lhbVar.m = th3Var.P;
                        lhbVar.d = th3Var.S;
                        uh3 uh3Var2 = (uh3) th3Var.getParent().getParent();
                        lhbVar.g = uh3Var2;
                        lhbVar.i = 0.0f;
                        lhbVar.h = 0.0f;
                        lhbVar.k = 1.0f;
                        if (th3Var.H && uh3Var2.g()) {
                            lhbVar.f = new ioa(new Path(), (byte) 17);
                            return true;
                        }
                        lhbVar.f = ihbVar;
                        return true;
                    }
                } else if (childAt instanceof tg3) {
                    tg3 tg3Var = (tg3) childAt;
                    ImageReceiver imageReceiver = tg3Var.Z1;
                    lg3 lg3Var = tg3Var.v0;
                    int i5 = (tg3Var.getDialogId() > j ? 1 : (tg3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && tg3Var.V())) {
                        lhbVar.a = childAt;
                        lhbVar.m = lg3Var;
                        lhbVar.b = imageReceiver;
                        lhbVar.g = (View) tg3Var.getParent();
                        if (z2) {
                            lhbVar.l = imageReceiver;
                            boolean z3 = lg3Var.w;
                        }
                        lhbVar.k = 1.0f;
                        b(lhbVar);
                        return true;
                    }
                } else if (childAt instanceof yc2) {
                    yc2 yc2Var = (yc2) childAt;
                    if (yc2Var.getMessageObject().e1() == i) {
                        lhbVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            lhbVar.c = yc2Var.T7;
                        } else {
                            lhbVar.c = yc2Var.getPhotoImage();
                        }
                        lhbVar.g = (View) yc2Var.getParent();
                        lhbVar.k = 1.0f;
                        b(lhbVar);
                        return true;
                    }
                } else if (childAt instanceof rl1) {
                    rl1 rl1Var = (rl1) childAt;
                    if (rl1Var.getMessageObject().e1() == i) {
                        lhbVar.a = childAt;
                        if (rl1Var.getMessageObject().k.media.storyItem.noforwards) {
                            lhbVar.b = rl1Var.getPhotoImage();
                        } else {
                            lhbVar.c = rl1Var.getPhotoImage();
                        }
                        lhbVar.g = (View) rl1Var.getParent();
                        lhbVar.k = 1.0f;
                        b(lhbVar);
                        return true;
                    }
                } else if ((childAt instanceof joa) && ub9Var != null) {
                    joa joaVar = (joa) childAt;
                    z77 messageObject = joaVar.getMessageObject();
                    if ((joaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.w4() && messageObject.e1() == i2 && messageObject.l.dialogId == j)) {
                        bb9 fastScroll = ub9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        lhbVar.a = childAt;
                        lhbVar.c = joaVar.c;
                        lhbVar.e = new y88(joaVar, fastScroll, iArr, (byte) 15);
                        lhbVar.g = (View) joaVar.getParent();
                        lhbVar.k = 1.0f;
                        b(lhbVar);
                        return true;
                    }
                } else if (childAt instanceof agc) {
                    agc agcVar = (agc) childAt;
                    if (agcVar.getDialogId() == j) {
                        wb0 wb0Var = agcVar.a;
                        lhbVar.a = wb0Var;
                        lhbVar.m = agcVar.U;
                        lhbVar.b = wb0Var.getImageReceiver();
                        lhbVar.g = (View) agcVar.getParent();
                        lhbVar.k = 1.0f;
                        b(lhbVar);
                        return true;
                    }
                } else if (childAt instanceof v79) {
                    v79 v79Var = (v79) childAt;
                    ne0 ne0Var = v79Var.h;
                    if (v79Var.E != j) {
                        continue;
                    } else {
                        if (ne0Var != null && ne0Var.getImageReceiver() != null && ne0Var.getImageReceiver().T != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (v79Var.n == i2 && z) {
                            lhbVar.a = ne0Var;
                            lhbVar.c = ne0Var.getImageReceiver();
                            lhbVar.g = (View) v79Var.getParent();
                            float alphaInternal = v79Var.getAlphaInternal() * v79Var.getAlpha();
                            lhbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                lhbVar.j = paint;
                                paint.setColor(etb.v0(etb.h5, v79Var.getResourcesProvider()));
                            }
                            b(lhbVar);
                            return true;
                        } else if (!z) {
                            u79 u79Var = v79Var.c;
                            lhbVar.a = u79Var;
                            lhbVar.m = v79Var.F;
                            lhbVar.b = u79Var.getImageReceiver();
                            lhbVar.g = (View) v79Var.getParent();
                            float alphaInternal2 = v79Var.getAlphaInternal() * v79Var.getAlpha();
                            lhbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                lhbVar.j = paint2;
                                paint2.setColor(etb.v0(etb.h5, v79Var.getResourcesProvider()));
                            }
                            b(lhbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof uz8) {
                    uz8 uz8Var = (uz8) childAt;
                    if (uz8Var.getDialogId() == j) {
                        lhbVar.a = uz8Var;
                        lhbVar.m = uz8Var.w0;
                        lhbVar.b = uz8Var.r;
                        lhbVar.g = (View) uz8Var.getParent();
                        lhbVar.k = 1.0f;
                        b(lhbVar);
                        return true;
                    }
                } else if (childAt instanceof z6b) {
                    z6b z6bVar = (z6b) childAt;
                    if (z6bVar.getPostInfo().b() == i2) {
                        lhbVar.a = z6bVar.getImageView();
                        lhbVar.m = z6bVar.getStoryAvatarParams();
                        lhbVar.c = z6bVar.getImageView().getImageReceiver();
                        lhbVar.g = (View) z6bVar.getParent();
                        lhbVar.k = 1.0f;
                        b(lhbVar);
                        return true;
                    }
                } else if (childAt instanceof rm6) {
                    rm6 rm6Var = (rm6) childAt;
                    if (rm6Var.getStoryItem() != null && rm6Var.getStoryItem().dialogId == j && rm6Var.getStoryItem().messageId == i) {
                        lhbVar.a = rm6Var.getAvatarImageView();
                        lhbVar.m = rm6Var.getStoryAvatarParams();
                        lhbVar.b = rm6Var.getAvatarImageView().getImageReceiver();
                        lhbVar.g = (View) rm6Var.getParent();
                        lhbVar.k = 1.0f;
                        b(lhbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                ihbVar = null;
            }
        }
        return false;
    }

    public mbb(fw8 fw8Var) {
        this.c = new int[2];
        this.b = fw8Var;
        this.a = null;
    }
}
