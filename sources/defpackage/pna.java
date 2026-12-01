package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class pna extends tg3 {
    public final qna b5;

    public pna(qna qnaVar, Context context) {
        super(context, true);
        this.b5 = qnaVar;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        qna qnaVar = this.b5;
        ArrayList arrayList = qnaVar.f;
        jla jlaVar = qnaVar.s;
        if (jlaVar != null && jlaVar.getAdapter() == qnaVar) {
            qnaVar.s.getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S < arrayList.size()) {
                return ((gy9) arrayList.get(S)).b;
            }
            return false;
        }
        return false;
    }
}
