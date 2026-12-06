package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class deb implements zjb {
    public final ce9 a;
    public final ly8 b;
    public final int[] c;
    public final boolean d;
    public ceb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public deb(ce9 ce9Var, boolean z) {
        this.c = new int[2];
        this.a = ce9Var;
        this.d = z;
        this.b = null;
    }

    public static deb a(ce9 ce9Var) {
        return new deb(ce9Var, false);
    }

    @Override
    public final void C(long j, int i, nc8 nc8Var) {
        ArrayList arrayList;
        int i2 = 0;
        ce9 ce9Var = this.a;
        if (ce9Var != null) {
            if (ce9Var.getParent() instanceof ti3) {
                ti3 ti3Var = (ti3) ce9Var.getParent();
                if (ti3Var.k(j)) {
                    ti3Var.c0.add(nc8Var);
                    return;
                } else {
                    nc8Var.run();
                    return;
                }
            } else if (ce9Var.getParent() instanceof cba) {
                cba cbaVar = (cba) ce9Var.getParent();
                ah4 ah4Var = cbaVar.y;
                yaa yaaVar = cbaVar.x;
                if (yaaVar != null && (arrayList = yaaVar.c) != null && ah4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            vaa vaaVar = (vaa) arrayList.get(i2);
                            if (vaaVar != null) {
                                TL_stories.StoryReaction storyReaction = vaaVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && ai3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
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
                        int K0 = ah4Var.K0();
                        int M0 = ah4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            ah4Var.g1(i2, ul.M(60.0f));
                            ce9Var.post(nc8Var);
                            return;
                        }
                    }
                }
                nc8Var.run();
                return;
            }
        }
        if (this.d) {
            vdb O1 = qh7.s1(uic.t0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            yt7.f(O1.a).k(yt7.A5, new Object[0]);
        }
        nc8Var.run();
    }

    public final void b(akb akbVar) {
        View view = akbVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof beb) {
            int[] iArr = this.c;
            ((beb) view).b(iArr);
            akbVar.h = iArr[0];
            akbVar.i = iArr[1] - this.s;
        } else if (view instanceof vm0) {
            akbVar.h = ((vm0) view).g3;
            akbVar.i = (view.getMeasuredHeight() - akbVar.g.getPaddingBottom()) - this.s;
        } else {
            akbVar.h = view.getPaddingTop();
            akbVar.i = (akbVar.g.getMeasuredHeight() - akbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void h(boolean z) {
        ceb cebVar = this.e;
        if (cebVar != null) {
            cebVar.h(z);
        }
    }

    @Override
    public final boolean l(long j, int i, int i2, int i3, akb akbVar) {
        ti3 ti3Var;
        ViewGroup viewGroup;
        boolean z;
        xjb xjbVar = null;
        akbVar.a = null;
        akbVar.b = null;
        akbVar.c = null;
        akbVar.e = null;
        ce9 ce9Var = this.a;
        if (ce9Var != null && (ce9Var.getParent() instanceof ti3)) {
            ti3Var = (ti3) ce9Var.getParent();
        } else {
            ti3Var = null;
        }
        if (ti3Var != null && !ti3Var.g()) {
            viewGroup = ti3Var.r;
        } else {
            viewGroup = ce9Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof si3) {
                    si3 si3Var = (si3) childAt;
                    if (si3Var.F == j) {
                        akbVar.a = childAt;
                        akbVar.b = si3Var.r;
                        akbVar.m = si3Var.P;
                        akbVar.d = si3Var.S;
                        ti3 ti3Var2 = (ti3) si3Var.getParent().getParent();
                        akbVar.g = ti3Var2;
                        akbVar.i = 0.0f;
                        akbVar.h = 0.0f;
                        akbVar.k = 1.0f;
                        if (si3Var.H && ti3Var2.g()) {
                            akbVar.f = new rqa(new Path(), (byte) 17);
                            return true;
                        }
                        akbVar.f = xjbVar;
                        return true;
                    }
                } else if (childAt instanceof sh3) {
                    sh3 sh3Var = (sh3) childAt;
                    ImageReceiver imageReceiver = sh3Var.Y1;
                    kh3 kh3Var = sh3Var.u0;
                    int i5 = (sh3Var.getDialogId() > j ? 1 : (sh3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && sh3Var.W())) {
                        akbVar.a = childAt;
                        akbVar.m = kh3Var;
                        akbVar.b = imageReceiver;
                        akbVar.g = (View) sh3Var.getParent();
                        if (z2) {
                            akbVar.l = imageReceiver;
                            boolean z3 = kh3Var.w;
                        }
                        akbVar.k = 1.0f;
                        b(akbVar);
                        return true;
                    }
                } else if (childAt instanceof qd2) {
                    qd2 qd2Var = (qd2) childAt;
                    if (qd2Var.getMessageObject().f1() == i) {
                        akbVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            akbVar.c = qd2Var.V7;
                        } else {
                            akbVar.c = qd2Var.getPhotoImage();
                        }
                        akbVar.g = (View) qd2Var.getParent();
                        akbVar.k = 1.0f;
                        b(akbVar);
                        return true;
                    }
                } else if (childAt instanceof km1) {
                    km1 km1Var = (km1) childAt;
                    if (km1Var.getMessageObject().f1() == i) {
                        akbVar.a = childAt;
                        if (km1Var.getMessageObject().k.media.storyItem.noforwards) {
                            akbVar.b = km1Var.getPhotoImage();
                        } else {
                            akbVar.c = km1Var.getPhotoImage();
                        }
                        akbVar.g = (View) km1Var.getParent();
                        akbVar.k = 1.0f;
                        b(akbVar);
                        return true;
                    }
                } else if ((childAt instanceof sqa) && ce9Var != null) {
                    sqa sqaVar = (sqa) childAt;
                    k97 messageObject = sqaVar.getMessageObject();
                    if ((sqaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.x4() && messageObject.f1() == i2 && messageObject.l.dialogId == j)) {
                        jd9 fastScroll = ce9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        akbVar.a = childAt;
                        akbVar.c = sqaVar.c;
                        akbVar.e = new db8(sqaVar, fastScroll, iArr, (byte) 15);
                        akbVar.g = (View) sqaVar.getParent();
                        akbVar.k = 1.0f;
                        b(akbVar);
                        return true;
                    }
                } else if (childAt instanceof ric) {
                    ric ricVar = (ric) childAt;
                    if (ricVar.getDialogId() == j) {
                        pc0 pc0Var = ricVar.a;
                        akbVar.a = pc0Var;
                        akbVar.m = ricVar.U;
                        akbVar.b = pc0Var.getImageReceiver();
                        akbVar.g = (View) ricVar.getParent();
                        akbVar.k = 1.0f;
                        b(akbVar);
                        return true;
                    }
                } else if (childAt instanceof fa9) {
                    fa9 fa9Var = (fa9) childAt;
                    gf0 gf0Var = fa9Var.h;
                    if (fa9Var.E != j) {
                        continue;
                    } else {
                        if (gf0Var != null && gf0Var.getImageReceiver() != null && gf0Var.getImageReceiver().T != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (fa9Var.n == i2 && z) {
                            akbVar.a = gf0Var;
                            akbVar.c = gf0Var.getImageReceiver();
                            akbVar.g = (View) fa9Var.getParent();
                            float alphaInternal = fa9Var.getAlphaInternal() * fa9Var.getAlpha();
                            akbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                akbVar.j = paint;
                                paint.setColor(svb.w0(svb.h5, fa9Var.getResourcesProvider()));
                            }
                            b(akbVar);
                            return true;
                        } else if (!z) {
                            ea9 ea9Var = fa9Var.c;
                            akbVar.a = ea9Var;
                            akbVar.m = fa9Var.F;
                            akbVar.b = ea9Var.getImageReceiver();
                            akbVar.g = (View) fa9Var.getParent();
                            float alphaInternal2 = fa9Var.getAlphaInternal() * fa9Var.getAlpha();
                            akbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                akbVar.j = paint2;
                                paint2.setColor(svb.w0(svb.h5, fa9Var.getResourcesProvider()));
                            }
                            b(akbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof c29) {
                    c29 c29Var = (c29) childAt;
                    if (c29Var.getDialogId() == j) {
                        akbVar.a = c29Var;
                        akbVar.m = c29Var.v0;
                        akbVar.b = c29Var.n;
                        akbVar.g = (View) c29Var.getParent();
                        akbVar.k = 1.0f;
                        b(akbVar);
                        return true;
                    }
                } else if (childAt instanceof o9b) {
                    o9b o9bVar = (o9b) childAt;
                    if (o9bVar.getPostInfo().b() == i2) {
                        akbVar.a = o9bVar.getImageView();
                        akbVar.m = o9bVar.getStoryAvatarParams();
                        akbVar.c = o9bVar.getImageView().getImageReceiver();
                        akbVar.g = (View) o9bVar.getParent();
                        akbVar.k = 1.0f;
                        b(akbVar);
                        return true;
                    }
                } else if (childAt instanceof co6) {
                    co6 co6Var = (co6) childAt;
                    if (co6Var.getStoryItem() != null && co6Var.getStoryItem().dialogId == j && co6Var.getStoryItem().messageId == i) {
                        akbVar.a = co6Var.getAvatarImageView();
                        akbVar.m = co6Var.getStoryAvatarParams();
                        akbVar.b = co6Var.getAvatarImageView().getImageReceiver();
                        akbVar.g = (View) co6Var.getParent();
                        akbVar.k = 1.0f;
                        b(akbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                xjbVar = null;
            }
        }
        return false;
    }

    public deb(ly8 ly8Var) {
        this.c = new int[2];
        this.b = ly8Var;
        this.a = null;
    }
}
