package defpackage;

import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class tn8 {
    public final hgc a;
    public final i3c b;
    public final long c;
    public final String d;
    public final ArrayList e;

    public tn8(sm8 sm8Var, hgc hgcVar, long j, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.c = j;
        this.d = str;
        this.e = arrayList;
        i3c i3cVar = new i3c();
        soc socVar = new soc();
        i3cVar.poll = socVar;
        soc socVar2 = hgcVar.poll;
        socVar.id = socVar2.id;
        socVar.flags = socVar2.flags;
        socVar.closed = socVar2.closed;
        socVar.public_voters = socVar2.public_voters;
        socVar.multiple_choice = socVar2.multiple_choice;
        socVar.open_answers = socVar2.open_answers;
        socVar.revoting_disabled = socVar2.revoting_disabled;
        socVar.shuffle_answers = socVar2.shuffle_answers;
        socVar.subscribers_only = socVar2.subscribers_only;
        socVar.countries_iso2 = socVar2.countries_iso2;
        socVar.hide_results_until_close = socVar2.hide_results_until_close;
        socVar.creator = socVar2.creator;
        socVar.quiz = socVar2.quiz;
        socVar.answers = new ArrayList<>(hgcVar.poll.answers);
        ArrayList<toc> arrayList3 = hgcVar.poll.answers;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            toc tocVar = arrayList3.get(i);
            i++;
            new toc().text = tocVar.text;
        }
        soc socVar3 = i3cVar.poll;
        soc socVar4 = hgcVar.poll;
        socVar3.question = socVar4.question;
        socVar3.close_period = socVar4.close_period;
        socVar3.close_date = socVar4.close_date;
        socVar3.hash = socVar4.hash;
        apc apcVar = hgcVar.results;
        if (apcVar != null && !TextUtils.isEmpty(apcVar.solution)) {
            apc apcVar2 = hgcVar.results;
            i3cVar.solution = apcVar2.solution;
            i3cVar.solution_entities = apcVar2.solution_entities;
            i3cVar.flags |= 2;
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            i3cVar.correct_answers = new ArrayList<>(arrayList2);
            i3cVar.flags |= 1;
        }
        if (sm8Var != null) {
            SparseArray sparseArray = sm8Var.a;
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int keyAt = sparseArray.keyAt(i2);
                jm8 jm8Var = (jm8) sparseArray.valueAt(i2);
                if (jm8Var instanceof om8) {
                    ?? v2cVar = new v2c();
                    v2cVar.url = ((om8) jm8Var).b;
                    v2cVar.optional = true;
                    sm8.k(i3cVar, keyAt, v2cVar);
                } else if (jm8Var instanceof qm8) {
                    sm8.k(i3cVar, keyAt, d0f.h(((qm8) jm8Var).b));
                } else if (jm8Var instanceof tm8) {
                    ?? v2cVar2 = new v2c();
                    d1c d1cVar = new d1c((byte) 0);
                    TLRPC.Document document = ((tm8) jm8Var).b;
                    d1cVar.id = document.id;
                    d1cVar.access_hash = document.access_hash;
                    d1cVar.file_reference = document.file_reference;
                    v2cVar2.id = d1cVar;
                    sm8.k(i3cVar, keyAt, v2cVar2);
                }
            }
            int size3 = sparseArray.size();
            for (int i3 = 0; i3 < size3; i3++) {
                int keyAt2 = sparseArray.keyAt(i3);
                jm8 jm8Var2 = (jm8) sparseArray.valueAt(i3);
                if (jm8Var2 instanceof om8) {
                    mfc mfcVar = new mfc();
                    tcd tcdVar = new tcd();
                    mfcVar.webpage = tcdVar;
                    String str2 = ((om8) jm8Var2).b;
                    tcdVar.display_url = str2;
                    tcdVar.url = str2;
                    sm8.l(hgcVar, keyAt2, mfcVar);
                } else if (jm8Var2 instanceof qm8) {
                    sm8.l(hgcVar, keyAt2, ((qm8) jm8Var2).b);
                } else if (jm8Var2 instanceof tm8) {
                    mfc mfcVar2 = new mfc();
                    mfcVar2.document = ((tm8) jm8Var2).b;
                    sm8.l(hgcVar, keyAt2, mfcVar2);
                }
            }
        }
        this.a = hgcVar;
        this.b = i3cVar;
    }
}
