package defpackage;

import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class os8 {
    public final TLRPC.TL_messageMediaPoll a;
    public final TLRPC.TL_inputMediaPoll b;
    public final long c;
    public final String d;
    public final ArrayList e;

    public os8(mr8 mr8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, long j, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.c = j;
        this.d = str;
        this.e = arrayList;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        gmc gmcVar = new gmc();
        tL_inputMediaPoll.poll = gmcVar;
        gmc gmcVar2 = tL_messageMediaPoll.poll;
        gmcVar.id = gmcVar2.id;
        gmcVar.flags = gmcVar2.flags;
        gmcVar.closed = gmcVar2.closed;
        gmcVar.public_voters = gmcVar2.public_voters;
        gmcVar.multiple_choice = gmcVar2.multiple_choice;
        gmcVar.open_answers = gmcVar2.open_answers;
        gmcVar.revoting_disabled = gmcVar2.revoting_disabled;
        gmcVar.shuffle_answers = gmcVar2.shuffle_answers;
        gmcVar.subscribers_only = gmcVar2.subscribers_only;
        gmcVar.countries_iso2 = gmcVar2.countries_iso2;
        gmcVar.hide_results_until_close = gmcVar2.hide_results_until_close;
        gmcVar.creator = gmcVar2.creator;
        gmcVar.quiz = gmcVar2.quiz;
        gmcVar.answers = new ArrayList<>(tL_messageMediaPoll.poll.answers);
        ArrayList<TLRPC.PollAnswer> arrayList3 = tL_messageMediaPoll.poll.answers;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            TLRPC.PollAnswer pollAnswer = arrayList3.get(i);
            i++;
            new TLRPC.TL_inputPollAnswer().text = pollAnswer.text;
        }
        gmc gmcVar3 = tL_inputMediaPoll.poll;
        gmc gmcVar4 = tL_messageMediaPoll.poll;
        gmcVar3.question = gmcVar4.question;
        gmcVar3.close_period = gmcVar4.close_period;
        gmcVar3.close_date = gmcVar4.close_date;
        gmcVar3.hash = gmcVar4.hash;
        jmc jmcVar = tL_messageMediaPoll.results;
        if (jmcVar != null && !TextUtils.isEmpty(jmcVar.solution)) {
            jmc jmcVar2 = tL_messageMediaPoll.results;
            tL_inputMediaPoll.solution = jmcVar2.solution;
            tL_inputMediaPoll.solution_entities = jmcVar2.solution_entities;
            tL_inputMediaPoll.flags |= 2;
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            tL_inputMediaPoll.correct_answers = new ArrayList<>(arrayList2);
            tL_inputMediaPoll.flags |= 1;
        }
        if (mr8Var != null) {
            SparseArray sparseArray = mr8Var.a;
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int keyAt = sparseArray.keyAt(i2);
                dr8 dr8Var = (dr8) sparseArray.valueAt(i2);
                if (dr8Var instanceof ir8) {
                    TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                    tL_inputMediaWebPage.url = ((ir8) dr8Var).b;
                    tL_inputMediaWebPage.optional = true;
                    mr8.k(tL_inputMediaPoll, keyAt, tL_inputMediaWebPage);
                } else if (dr8Var instanceof kr8) {
                    mr8.k(tL_inputMediaPoll, keyAt, hre.h(((kr8) dr8Var).b));
                } else if (dr8Var instanceof nr8) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                    z5c z5cVar = new z5c((byte) 0);
                    TLRPC.Document document = ((nr8) dr8Var).b;
                    z5cVar.id = document.id;
                    z5cVar.access_hash = document.access_hash;
                    z5cVar.file_reference = document.file_reference;
                    tL_inputMediaDocument.id = z5cVar;
                    mr8.k(tL_inputMediaPoll, keyAt, tL_inputMediaDocument);
                }
            }
            int size3 = sparseArray.size();
            for (int i3 = 0; i3 < size3; i3++) {
                int keyAt2 = sparseArray.keyAt(i3);
                dr8 dr8Var2 = (dr8) sparseArray.valueAt(i3);
                if (dr8Var2 instanceof ir8) {
                    TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                    d5d d5dVar = new d5d();
                    tL_messageMediaWebPage.webpage = d5dVar;
                    String str2 = ((ir8) dr8Var2).b;
                    d5dVar.display_url = str2;
                    d5dVar.url = str2;
                    mr8.l(tL_messageMediaPoll, keyAt2, tL_messageMediaWebPage);
                } else if (dr8Var2 instanceof kr8) {
                    mr8.l(tL_messageMediaPoll, keyAt2, ((kr8) dr8Var2).b);
                } else if (dr8Var2 instanceof nr8) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_messageMediaDocument.document = ((nr8) dr8Var2).b;
                    mr8.l(tL_messageMediaPoll, keyAt2, tL_messageMediaDocument);
                }
            }
        }
        this.a = tL_messageMediaPoll;
        this.b = tL_inputMediaPoll;
    }
}
