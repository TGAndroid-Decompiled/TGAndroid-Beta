package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class pn extends ro {
    public final byte b;

    public pn(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                qn qnVar = (qn) obj;
                if (qnVar.e != f) {
                    qnVar.e = f;
                    qnVar.g.invalidate();
                    return;
                }
                return;
            case 1:
                ((ImageReceiver) obj).i1 = f;
                return;
            case 2:
                ((ClippingImageView) obj).setAnimationProgress(f);
                return;
            case 3:
                ((PhotoViewer) obj).setAnimationValue(f);
                return;
            case 4:
                ((yh3) obj).setClipProgress(f);
                return;
            case 5:
                ((i31) obj).setInOutOffset(f);
                return;
            case 6:
                kw1.Md = (int) f;
                return;
            case 7:
                ((vd2) obj).setTimeAlpha(f);
                return;
            case 8:
                ((la7) obj).d = f;
                return;
            case 9:
                ((z52) obj).b(f);
                return;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                return;
            case 11:
                ((lz8) obj).setCrossfadeProgress(f);
                return;
            case 12:
                p99 p99Var = (p99) obj;
                p99Var.H = f;
                p99Var.c();
                p99Var.invalidateSelf();
                return;
            case 13:
                p99 p99Var2 = (p99) obj;
                p99Var2.I = f;
                p99Var2.invalidateSelf();
                return;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                return;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                return;
            case 16:
                b6a b6aVar = (b6a) obj;
                if (b6aVar.a != f) {
                    b6aVar.a = f;
                    SecretMediaViewer secretMediaViewer = b6aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (b6aVar.b) {
                        qua quaVar = secretMediaViewer.R;
                        quaVar.setPivotX(quaVar.getWidth());
                        qua quaVar2 = secretMediaViewer.R;
                        quaVar2.setPivotY(quaVar2.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.R.setScaleX(f3);
                        secretMediaViewer.R.setScaleY(f3);
                        loc locVar = secretMediaViewer.P;
                        if (locVar.y != f2) {
                            locVar.y = f2;
                            locVar.v.invalidate();
                            return;
                        }
                        return;
                    }
                    if (b6aVar.c) {
                        b6aVar.setTranslationY((1.0f - f) * bm.O(24.0f));
                    }
                    secretMediaViewer.Q.setAlpha(f);
                    return;
                }
                return;
            case 17:
                ktb ktbVar = (ktb) obj;
                ktbVar.setAnimationProgress(f);
                ktbVar.invalidate();
                return;
            case 18:
                ltb ltbVar = (ltb) obj;
                ltb.a(ltbVar, f);
                ltbVar.invalidate();
                return;
            case 19:
                jub jubVar = (jub) obj;
                jub.a(jubVar, f);
                jubVar.invalidate();
                return;
            default:
                ((nkc) obj).C0(f);
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((qn) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).i1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((yh3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((i31) obj).inOutOffset);
            case 6:
                return Float.valueOf(kw1.Md);
            case 7:
                return Float.valueOf(((vd2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((la7) obj).d);
            case 9:
                return Float.valueOf(((z52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((lz8) obj).T);
            case 12:
                return Float.valueOf(((p99) obj).H);
            case 13:
                return Float.valueOf(((p99) obj).I);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((b6a) obj).a);
            case 17:
                return Float.valueOf(((ktb) obj).s);
            case 18:
                return Float.valueOf(((ltb) obj).h);
            case 19:
                return Float.valueOf(((jub) obj).f);
            default:
                return Float.valueOf(((nkc) obj).u1);
        }
    }
}
