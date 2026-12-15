package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class ggb implements cmb {
    public final ag9 a;
    public final l09 b;
    public final int[] c;
    public final boolean d;
    public fgb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public ggb(ag9 ag9Var, boolean z) {
        this.c = new int[2];
        this.a = ag9Var;
        this.d = z;
        this.b = null;
    }

    public static ggb a(ag9 ag9Var) {
        return new ggb(ag9Var, false);
    }

    public final void b(dmb dmbVar) {
        View view = dmbVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof egb) {
            int[] iArr = this.c;
            ((egb) view).b(iArr);
            dmbVar.h = iArr[0];
            dmbVar.i = iArr[1] - this.s;
        } else if (view instanceof bn0) {
            dmbVar.h = ((bn0) view).g3;
            dmbVar.i = (view.getMeasuredHeight() - dmbVar.g.getPaddingBottom()) - this.s;
        } else {
            dmbVar.h = view.getPaddingTop();
            dmbVar.i = (dmbVar.g.getMeasuredHeight() - dmbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void i(boolean z) {
        fgb fgbVar = this.e;
        if (fgbVar != null) {
            fgbVar.i(z);
        }
    }

    @Override
    public final void j0(long j, int i, ke8 ke8Var) {
        ArrayList arrayList;
        int i2 = 0;
        ag9 ag9Var = this.a;
        if (ag9Var != null) {
            if (ag9Var.getParent() instanceof kj3) {
                kj3 kj3Var = (kj3) ag9Var.getParent();
                if (kj3Var.k(j)) {
                    kj3Var.c0.add(ke8Var);
                    return;
                } else {
                    ke8Var.run();
                    return;
                }
            } else if (ag9Var.getParent() instanceof uca) {
                uca ucaVar = (uca) ag9Var.getParent();
                qh4 qh4Var = ucaVar.y;
                qca qcaVar = ucaVar.x;
                if (qcaVar != null && (arrayList = qcaVar.c) != null && qh4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            nca ncaVar = (nca) arrayList.get(i2);
                            if (ncaVar != null) {
                                TL_stories.StoryReaction storyReaction = ncaVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && ri3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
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
                        int K0 = qh4Var.K0();
                        int M0 = qh4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            qh4Var.g1(i2, bm.M(60.0f));
                            ag9Var.post(ke8Var);
                            return;
                        }
                    }
                }
                ke8Var.run();
                return;
            }
        }
        if (this.d) {
            yfb O1 = ij7.s1(wkc.t0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            ov7.f(O1.a).k(ov7.A5, new Object[0]);
        }
        ke8Var.run();
    }

    @Override
    public final boolean w(long j, int i, int i2, int i3, dmb dmbVar) {
        kj3 kj3Var;
        ViewGroup viewGroup;
        boolean z;
        amb ambVar = null;
        dmbVar.a = null;
        dmbVar.b = null;
        dmbVar.c = null;
        dmbVar.e = null;
        ag9 ag9Var = this.a;
        if (ag9Var != null && (ag9Var.getParent() instanceof kj3)) {
            kj3Var = (kj3) ag9Var.getParent();
        } else {
            kj3Var = null;
        }
        if (kj3Var != null && !kj3Var.g()) {
            viewGroup = kj3Var.r;
        } else {
            viewGroup = ag9Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof jj3) {
                    jj3 jj3Var = (jj3) childAt;
                    if (jj3Var.F == j) {
                        dmbVar.a = childAt;
                        dmbVar.b = jj3Var.r;
                        dmbVar.m = jj3Var.P;
                        dmbVar.d = jj3Var.S;
                        kj3 kj3Var2 = (kj3) jj3Var.getParent().getParent();
                        dmbVar.g = kj3Var2;
                        dmbVar.i = 0.0f;
                        dmbVar.h = 0.0f;
                        dmbVar.k = 1.0f;
                        if (jj3Var.H && kj3Var2.g()) {
                            dmbVar.f = new jpa(new Path(), (byte) 18);
                            return true;
                        }
                        dmbVar.f = ambVar;
                        return true;
                    }
                } else if (childAt instanceof ji3) {
                    ji3 ji3Var = (ji3) childAt;
                    ImageReceiver imageReceiver = ji3Var.Y1;
                    bi3 bi3Var = ji3Var.u0;
                    int i5 = (ji3Var.getDialogId() > j ? 1 : (ji3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && ji3Var.V())) {
                        dmbVar.a = childAt;
                        dmbVar.m = bi3Var;
                        dmbVar.b = imageReceiver;
                        dmbVar.g = (View) ji3Var.getParent();
                        if (z2) {
                            dmbVar.l = imageReceiver;
                            boolean z3 = bi3Var.w;
                        }
                        dmbVar.k = 1.0f;
                        b(dmbVar);
                        return true;
                    }
                } else if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    if (yd2Var.getMessageObject().f1() == i) {
                        dmbVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            dmbVar.c = yd2Var.Y7;
                        } else {
                            dmbVar.c = yd2Var.getPhotoImage();
                        }
                        dmbVar.g = (View) yd2Var.getParent();
                        dmbVar.k = 1.0f;
                        b(dmbVar);
                        return true;
                    }
                } else if (childAt instanceof lm1) {
                    lm1 lm1Var = (lm1) childAt;
                    if (lm1Var.getMessageObject().f1() == i) {
                        dmbVar.a = childAt;
                        if (lm1Var.getMessageObject().k.media.storyItem.noforwards) {
                            dmbVar.b = lm1Var.getPhotoImage();
                        } else {
                            dmbVar.c = lm1Var.getPhotoImage();
                        }
                        dmbVar.g = (View) lm1Var.getParent();
                        dmbVar.k = 1.0f;
                        b(dmbVar);
                        return true;
                    }
                } else if ((childAt instanceof qsa) && ag9Var != null) {
                    qsa qsaVar = (qsa) childAt;
                    xa7 messageObject = qsaVar.getMessageObject();
                    if ((qsaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.y4() && messageObject.f1() == i2 && messageObject.l.dialogId == j)) {
                        hf9 fastScroll = ag9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        dmbVar.a = childAt;
                        dmbVar.c = qsaVar.c;
                        dmbVar.e = new bd8(qsaVar, fastScroll, iArr, (byte) 15);
                        dmbVar.g = (View) qsaVar.getParent();
                        dmbVar.k = 1.0f;
                        b(dmbVar);
                        return true;
                    }
                } else if (childAt instanceof tkc) {
                    tkc tkcVar = (tkc) childAt;
                    if (tkcVar.getDialogId() == j) {
                        vc0 vc0Var = tkcVar.a;
                        dmbVar.a = vc0Var;
                        dmbVar.m = tkcVar.U;
                        dmbVar.b = vc0Var.getImageReceiver();
                        dmbVar.g = (View) tkcVar.getParent();
                        dmbVar.k = 1.0f;
                        b(dmbVar);
                        return true;
                    }
                } else if (childAt instanceof cc9) {
                    cc9 cc9Var = (cc9) childAt;
                    mf0 mf0Var = cc9Var.h;
                    if (cc9Var.E != j) {
                        continue;
                    } else {
                        if (mf0Var != null && mf0Var.getImageReceiver() != null && mf0Var.getImageReceiver().T != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (cc9Var.n == i2 && z) {
                            dmbVar.a = mf0Var;
                            dmbVar.c = mf0Var.getImageReceiver();
                            dmbVar.g = (View) cc9Var.getParent();
                            float alphaInternal = cc9Var.getAlphaInternal() * cc9Var.getAlpha();
                            dmbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                dmbVar.j = paint;
                                paint.setColor(vxb.u0(vxb.b5, cc9Var.getResourcesProvider()));
                            }
                            b(dmbVar);
                            return true;
                        } else if (!z) {
                            bc9 bc9Var = cc9Var.c;
                            dmbVar.a = bc9Var;
                            dmbVar.m = cc9Var.F;
                            dmbVar.b = bc9Var.getImageReceiver();
                            dmbVar.g = (View) cc9Var.getParent();
                            float alphaInternal2 = cc9Var.getAlphaInternal() * cc9Var.getAlpha();
                            dmbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                dmbVar.j = paint2;
                                paint2.setColor(vxb.u0(vxb.b5, cc9Var.getResourcesProvider()));
                            }
                            b(dmbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof d49) {
                    d49 d49Var = (d49) childAt;
                    if (d49Var.getDialogId() == j) {
                        dmbVar.a = d49Var;
                        dmbVar.m = d49Var.v0;
                        dmbVar.b = d49Var.n;
                        dmbVar.g = (View) d49Var.getParent();
                        dmbVar.k = 1.0f;
                        b(dmbVar);
                        return true;
                    }
                } else if (childAt instanceof sbb) {
                    sbb sbbVar = (sbb) childAt;
                    if (sbbVar.getPostInfo().b() == i2) {
                        dmbVar.a = sbbVar.getImageView();
                        dmbVar.m = sbbVar.getStoryAvatarParams();
                        dmbVar.c = sbbVar.getImageView().getImageReceiver();
                        dmbVar.g = (View) sbbVar.getParent();
                        dmbVar.k = 1.0f;
                        b(dmbVar);
                        return true;
                    }
                } else if (childAt instanceof cq6) {
                    cq6 cq6Var = (cq6) childAt;
                    if (cq6Var.getStoryItem() != null && cq6Var.getStoryItem().dialogId == j && cq6Var.getStoryItem().messageId == i) {
                        dmbVar.a = cq6Var.getAvatarImageView();
                        dmbVar.m = cq6Var.getStoryAvatarParams();
                        dmbVar.b = cq6Var.getAvatarImageView().getImageReceiver();
                        dmbVar.g = (View) cq6Var.getParent();
                        dmbVar.k = 1.0f;
                        b(dmbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                ambVar = null;
            }
        }
        return false;
    }

    public ggb(l09 l09Var) {
        this.c = new int[2];
        this.b = l09Var;
        this.a = null;
    }
}
